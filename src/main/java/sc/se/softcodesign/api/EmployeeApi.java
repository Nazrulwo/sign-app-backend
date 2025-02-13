package sc.se.softcodesign.api;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sc.se.softcodesign.dto.request.EmployeeDto;
import sc.se.softcodesign.dto.request.LogoutRequest;
import sc.se.softcodesign.dto.response.EmployeeResponseDto;
import sc.se.softcodesign.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeApi {

    private final EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseDto> createEmployee(
            @RequestBody EmployeeDto employeeDto) {
        return ResponseEntity.ok(employeeService.createEmployee(employeeDto));
    }

    @PostMapping("/getallemployee")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees() {
        return  ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping("/toggleStatus")
    public ResponseEntity<String> toggleEmployeeStatus(@RequestParam Long employeeId) {
        boolean updated = employeeService.toggleEmployeeStatus(employeeId);
        if (updated) {
            return ResponseEntity.ok("Employee status updated successfully.");
        } else {
            return ResponseEntity.status(400).body("Failed to update employee status.");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<String> employeeLogout(@RequestBody LogoutRequest logoutRequest) {
        try {
            boolean success = employeeService.logoutEmployee(logoutRequest.pinCode());
            if (success) {
                return ResponseEntity.ok("Employee logged out successfully.");
            } else {
                return ResponseEntity.status(400).body("Invalid PIN code or employee already inactive.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("An error occurred while logging out.");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteEmployee(@RequestParam Long employeeId) {
        boolean deleted = employeeService.deleteEmployee(employeeId);
        if (deleted) {
            return ResponseEntity.ok("Employee deleted successfully.");
        } else {
            return ResponseEntity.status(400).body("Failed to delete employee.");
        }
    }

    @PostMapping("/resetPin")
    public ResponseEntity<String> resetEmployeePin(@RequestParam Long employeeId) {
        boolean reset = employeeService.resetEmployeePin(employeeId);
        if (reset) {
            return ResponseEntity.ok("Employee PIN reset successfully.");
        } else {
            return ResponseEntity.status(400).body("Failed to reset PIN.");
        }
    }
}
