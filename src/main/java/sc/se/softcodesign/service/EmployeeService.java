package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.converter.EmployeeConverter;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.db.repository.EmployeeRepository;
import sc.se.softcodesign.dto.request.EmployeeDto;
import sc.se.softcodesign.dto.response.EmployeeResponseDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeResponseDto createEmployee(EmployeeDto employeeDto) {
        Employee savedEmployee = employeeRepository.save(EmployeeConverter.toEntity(employeeDto));
        return EmployeeConverter.toDto(savedEmployee);
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> allEmployee = employeeRepository.findAll();
        return allEmployee.stream().map(EmployeeConverter::toDto).toList();
    }

}
