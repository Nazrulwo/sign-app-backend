package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class VisitDto {
    @JsonProperty("visitorFirstName")
    private String visitorFirstName;

    @JsonProperty("visitorLastName")
    private String visitorLastName;

    @JsonProperty("visitorOrganizationName")
    private String visitorOrganizationName;

    @JsonProperty("visitorEmail")
    private String visitorEmail;

    @JsonProperty("visitorPhoneNumber")
    private String visitorPhoneNumber;

    @JsonProperty("visitorHostEmail")
    private String visitorHostEmail;
}
