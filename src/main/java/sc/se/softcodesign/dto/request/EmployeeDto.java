package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeDto {
    @JsonProperty("employeeFirstName")
    private String employeeFirstName;

    @JsonProperty("employeeLastName")
    private String employeeLastName;

    @JsonProperty("employeeEmail")
    private String employeeEmail;

    @JsonProperty("isActive")
    private boolean isActive;

    @JsonProperty("pinCode")
    private String pinCode;
}
