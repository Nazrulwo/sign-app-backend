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

    public EmployeeResponseDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeConverter.toEntity(employeeDto);

        String employeePin = String.format("%04d", new Random().nextInt(10000));
        employee.setEmployeePin(employeePin);

        Employee savedEmployee = employeeRepository.save(employee);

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

        if (employee == null) {
            return false;
        }

        if (!employee.isActive()) {
            throw new IllegalStateException("Inactive employees cannot log out.");
        }

        employee.setActive(false);
        employee.setEmployeeLogoutTime(LocalDateTime.now());
        employeeRepository.save(employee);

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

    public void sendFailedAttemptAlert(String message) {
        String adminEmail = "admin@softcode.se";
        String subject = "ALERT: Multiple Failed PIN Attempts";
        String body = "An employee has entered the wrong PIN 3 times. \n\nDetails: " + message;

        emailService.sendFailedAttemptAlert("User entered wrong PIN 3 times.");
    }

}
