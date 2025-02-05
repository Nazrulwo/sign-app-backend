package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.converter.EmployeeConverter;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.db.repository.EmployeeRepository;
import sc.se.softcodesign.dto.request.EmployeeDto;
import sc.se.softcodesign.dto.response.EmployeeResponseDto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmailService emailService;
    private static int failedCount = 0;
    private static boolean warningEmailSent = false;

    public EmployeeResponseDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeConverter.toEntity(employeeDto);

        String employeePin = String.format("%04d", new Random().nextInt(10000));
        employee.setEmployeePin(employeePin);

        Employee savedEmployee = employeeRepository.save(employee);

        if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
            String subject = "Your Employee PIN Code";
            String body = "Dear " + employee.getFirstName() + ",\n\n"
                    + "Your employee PIN code is: " + employeePin + "\n\n"
                    + "Please use this PIN for authentication.\n\n"
                    + "Best Regards,\nYour Company";

            emailService.sendEmail(employee.getEmail(), subject, body);
        }

        return EmployeeConverter.toDto(savedEmployee);
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> allEmployees = employeeRepository.findAll();
        return allEmployees.stream().map(EmployeeConverter::toDto).toList();
    }

    public boolean toggleEmployeeStatus(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with ID: " + employeeId));

        employee.setActive(!employee.isActive());
        employeeRepository.save(employee);
        return true;
    }

    public boolean logoutEmployee(String pinCode) {
        Employee employee = employeeRepository.findByEmployeePin(pinCode).orElse(null);

        if (employee == null || !employee.isActive()) {
            failedCount++;

            if (failedCount >= 3 && !warningEmailSent) {
                warningEmailSent = true;
                sendFailedAttemptAlert();
            }
            return false;
        }

        failedCount = 0;
        warningEmailSent = false;


        employee.setEmployeeLogoutTime(LocalDateTime.now());
        employeeRepository.save(employee);

        String employeeEmail = employee.getEmail();
        if (employeeEmail != null && !employeeEmail.isEmpty()) {
            String subject = "Logout Confirmation";
            String body = "Dear " + employee.getFirstName() + ",\n\n"
                    + "You have successfully logged out at " + LocalDateTime.now() + ".\n\n"
                    + "If this wasn't you, please contact the admin immediately.\n\n"
                    + "Best Regards,\nYour Company";

            emailService.sendEmail(employeeEmail, subject, body);
        }

        return true;
    }

    public boolean deleteEmployee(Long employeeId) {
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return true;
        } else {
            return false;
        }
    }

    public void sendFailedAttemptAlert() {
        String msg = "User entered wrong PIN %s times .".formatted(failedCount);
        emailService.sendFailedAttemptAlert(msg);
    }
}
