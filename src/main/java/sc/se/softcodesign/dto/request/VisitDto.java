package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class VisitDto {
    @JsonProperty("visitorName")
    private String visitorName;

    @JsonProperty("visitorOrganizationName")
    private String visitorOrganizationName;

    @JsonProperty("visitorEmail")
    private String visitorEmail;

    @JsonProperty("visitorPhoneNumber")
    private String visitorPhoneNumber;

    @JsonProperty("visitorHostEmail")
    private String visitorHostEmail;
}
