package sc.se.softcodesign.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import sc.se.softcodesign.dto.request.EmployeeDto;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = false)
@Data
public class EmployeeResponseDto extends EmployeeDto {
    private Long employeeId;
    private String employeePin;
    private LocalDateTime createdAt;
    private LocalDateTime employeeLogoutTime;
}
