package sc.se.softcodesign.converter;

import org.modelmapper.ModelMapper;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.dto.request.EmployeeDto;
import sc.se.softcodesign.dto.response.EmployeeResponseDto;

public class EmployeeConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    private EmployeeConverter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static EmployeeResponseDto toDto(Employee employee) {
        EmployeeResponseDto responseDto = modelMapper.map(employee, EmployeeResponseDto.class);
        responseDto.setEmployeePin(employee.getEmployeePin());
        responseDto.setCreatedAt(employee.getCreatedAt());
        responseDto.setEmployeeLogoutTime(employee.getEmployeeLogoutTime());
        return responseDto;
    }

    public static Employee toEntity(EmployeeDto dto) {
        Employee employee = modelMapper.map(dto, Employee.class);
        employee.setCreatedBy(2L);
        employee.setActive(dto.isActive());
        return employee;
    }
}
