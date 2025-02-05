package sc.se.softcodesign.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import sc.se.softcodesign.dto.request.VisitDto;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class VisitResponseDto extends VisitDto {
    private Long id;
    private String visitorFirstName;
    private String visitorLastName;
    private String visitorEmail;
    private String visitorPhoneNumber;
    private String visitorOrganizationName;
    private String visitorHostEmail;
    private LocalDateTime visitStartTime;
    private LocalDateTime visitEndTime;
}
