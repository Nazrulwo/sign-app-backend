package sc.se.softcodesign.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import sc.se.softcodesign.dto.request.VisitDto;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class VisitDetailsDto extends VisitResponseDto {
    private LocalDateTime visitStartTime;
    private LocalDateTime visitEndTime;
    private String hostName;
    private String visitEndedBy;
}
