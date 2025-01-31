package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VisitDto {
    @NotNull
    @Size(min = 1)
    @JsonProperty("visitorFirstName")
    private String visitorFirstName;

    @NotNull
    @Size(min = 1)
    @JsonProperty("visitorLastName")
    private String visitorLastName;

    @JsonProperty("visitorOrganizationName")
    private String visitorOrganizationName;

    @JsonProperty("visitorEmail")
    private String visitorEmail;

    @NotNull
    @Size(min = 1)
    @JsonProperty("visitorPhoneNumber")
    private String visitorPhoneNumber;

    @NotNull
    @Size(min = 1)
    @JsonProperty("visitorHostEmail")
    private String visitorHostEmail;
}
