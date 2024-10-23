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
        visitResponseDto.setVisitorName(visit.getVisitor().getVisitorName());
        visitResponseDto.setVisitorEmail(visit.getVisitor().getVisitorEmail());
        visitResponseDto.setVisitorPhoneNumber(visit.getVisitor().getVisitorPhone());
        visitResponseDto.setVisitorOrganizationName(visit.getVisitorOrganization().getOrganizationName());
        visitResponseDto.setVisitorHostEmail(visit.getVisitorHost().getEmail());
        visitResponseDto.setVisitStartTime(visit.getVisitStartTime());
        return visitResponseDto;
    }

    public static List<VisitResponseDto> toDtoList(List<Visit> visits) {
        return visits.stream().map(VisitConverter::toDto).collect(Collectors.toList());
    }
}
