package sc.se.softcodesign.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sc.se.softcodesign.converter.EmployeeConverter;
import sc.se.softcodesign.db.annotations.EnableDeletedFilter;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.db.repository.EmployeeRepository;
import sc.se.softcodesign.dto.request.EmployeeDto;
import sc.se.softcodesign.dto.response.EmployeeResponseDto;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Random;

// TODO: Cleanup deleted employees after 6 months
@Service
@Transactional
@EnableDeletedFilter(Employee.class)
@Slf4j
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmailService emailService;
    private final int initialFailedAttemptAlert;
    private final String hashSalt = "softcodesign-qwEhJaNmC723";
    private final Random random;

    private static int failedCount = 0; // TODO: Temporary solution, should be stored in DB
    private static int mailSendingFactor = 3;

    public EmployeeService(EmployeeRepository employeeRepository,
                           EmailService emailService,
                           @Value("${app.failed-logout-attempt-alert}") int initialFailedAttemptAlert) {
        this.employeeRepository = employeeRepository;
        this.emailService = emailService;
        this.initialFailedAttemptAlert = initialFailedAttemptAlert;
        mailSendingFactor = initialFailedAttemptAlert;
        Random random;
        try {
            random = SecureRandom.getInstanceStrong();
        } catch (Exception e) {
            log.warn("SecureRandom not available, using Random instead", e);
            random = new Random();
        }
        this.random = random;
    }


    public EmployeeResponseDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeConverter.toEntity(employeeDto);

        String employeePin = String.format("%04d", new Random().nextInt(10000));
        employee.setEmployeePin(hashPin(employeePin));

        Employee savedEmployee = employeeRepository.save(employee);

        if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
            emailService.sendEmployeePin(employee.getEmail(), employee.getFirstName(), employeePin);
        }

        return EmployeeConverter.toDto(savedEmployee);
    }


    private String hashPin(String pin) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            // Combine the raw pin with the pepper
            byte[] hashBytes = digest.digest((pin + hashSalt).getBytes(StandardCharsets.UTF_8));
            // Encode as Base64 (or hex if you prefer)
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            // This should never happen for SHA-256
            throw new IllegalStateException("SHA-256 not available", e);
        }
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
        Employee employee = employeeRepository.findByEmployeePin(hashPin(pinCode)).orElse(null);

        if (handleFailedLogoutAttempt(employee)) return false;

        resetFailedAttemptCount();


        employee.setEmployeeLogoutTime(LocalDateTime.now());
        employeeRepository.save(employee);

        String employeeEmail = employee.getEmail();
        if (employeeEmail != null && !employeeEmail.isEmpty()) {
            emailService.sendEmployeeSuccessfulLogut(employeeEmail, employee.getFirstName());
        }
        return true;
    }

    private void resetFailedAttemptCount() {
        failedCount = 0;
        mailSendingFactor = this.initialFailedAttemptAlert;
    }

    private boolean handleFailedLogoutAttempt(Employee employee) {
        if (employee == null || !employee.isActive()) {
            failedCount++;

            if (failedCount >= mailSendingFactor) {
                mailSendingFactor = Math.min(mailSendingFactor * 3, 3000);
                sendFailedAttemptAlert();
            }
            return true;
        }
        return false;
    }

    public boolean deleteEmployee(Long employeeId) {
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return true;
        } else {
            return false;
        }
    }

    private void sendFailedAttemptAlert() {
        String msg = "User entered wrong PIN %s times .".formatted(failedCount);
        emailService.sendFailedAttemptAlert(msg);
    }

    public boolean resetEmployeePin(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with ID: " + employeeId));

        String newPin = String.format("%04d", random.nextInt(10000));
        employee.setEmployeePin(hashPin(newPin));

        employeeRepository.save(employee);

        if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
            emailService.sendEmployeePin(employee.getEmail(), employee.getFirstName(), newPin);
        }

        return true;
    }
}
