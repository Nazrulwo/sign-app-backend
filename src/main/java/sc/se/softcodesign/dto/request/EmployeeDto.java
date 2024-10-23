package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeDto {
    @JsonProperty("employeeName")
    private String employeeName;

    @JsonProperty("employeeEmail")
    private String employeeEmail;

    @JsonProperty("isActive")
    private boolean isActive;
}
