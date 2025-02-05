package sc.se.softcodesign.converter;
import sc.se.softcodesign.db.entity.Visit;
import sc.se.softcodesign.dto.response.VisitResponseDto;
import java.util.List;
import java.util.stream.Collectors;

public class VisitConverter {

    private VisitConverter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static VisitResponseDto toDto(Visit visit) {
        VisitResponseDto visitResponseDto = new VisitResponseDto();
        visitResponseDto.setId(visit.getVisitId());
        visitResponseDto.setVisitorFirstName(visit.getVisitor().getVisitorFirstName());
        visitResponseDto.setVisitorLastName(visit.getVisitor().getVisitorLastName());
        visitResponseDto.setVisitorEmail(visit.getVisitor().getVisitorEmail());
        visitResponseDto.setVisitorPhoneNumber(visit.getVisitor().getVisitorPhone());

        if (visit.getVisitorOrganization() != null) {
            visitResponseDto.setVisitorOrganizationName(visit.getVisitorOrganization().getOrganizationName());
        } else {
            visitResponseDto.setVisitorOrganizationName("");
        }

        visitResponseDto.setVisitorHostEmail(visit.getVisitorHost().getEmail());
        visitResponseDto.setVisitStartTime(visit.getVisitStartTime());
        visitResponseDto.setVisitEndTime(visit.getVisitEndTime());
        return visitResponseDto;
    }

    public static List<VisitResponseDto> toDtoList(List<Visit> visits) {
        return visits.stream().map(VisitConverter::toDto).toList();
    }
}
