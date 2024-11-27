package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.converter.VisitConverter;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.db.entity.Visit;
import sc.se.softcodesign.db.entity.Visitor;
import sc.se.softcodesign.db.entity.VisitorOrganization;
import sc.se.softcodesign.db.repository.EmployeeRepository;
import sc.se.softcodesign.db.repository.VisitRepository;
import sc.se.softcodesign.db.repository.VisitorOrganizationRepository;
import sc.se.softcodesign.db.repository.VisitorRepository;
import sc.se.softcodesign.dto.request.VisitDto;
import sc.se.softcodesign.dto.response.VisitResponseDto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VisitService {

    private final VisitorOrganizationRepository visitorOrganizationRepository;
    private final VisitRepository visitRepository;
    private final VisitorRepository visitorRepository;
    private final EmployeeRepository employeeRepository;

    public VisitResponseDto createVisit(VisitDto visitDto) {
        Employee employee = employeeRepository.findByEmail(visitDto.getVisitorHostEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee ID"));

        VisitResponseDto visitResponseDto = new VisitResponseDto();
        Visit visit = new Visit();

        Optional<VisitorOrganization> visitorOrg = visitorOrganizationRepository
                .findByOrganizationNameContainingIgnoreCase(visitDto.getVisitorOrganizationName());

        VisitorOrganization visitorOrganization;
        if (visitorOrg.isPresent()) {
            visitorOrganization = visitorOrg.get();
        } else {
            visitorOrganization = new VisitorOrganization();
            visitorOrganization.setOrganizationName(visitDto.getVisitorOrganizationName());
            visitorOrganization.setCreatedBy(1L);
            visitorOrganizationRepository.save(visitorOrganization);
        }
        visit.setVisitorOrganization(visitorOrganization);

        Optional<Visitor> visitor = visitorRepository.findByVisitorEmail(visitDto.getVisitorEmail());
        Visitor newVisitor;
        if (visitor.isPresent()) {
            newVisitor = visitor.get();
        } else {
            newVisitor = new Visitor();
            newVisitor.setVisitorEmail(visitDto.getVisitorEmail());
            newVisitor.setVisitorPhone(visitDto.getVisitorPhoneNumber());
            newVisitor.setVisitorName(visitDto.getVisitorName());
            newVisitor.setVisitorOrganization(visitorOrganization);
            newVisitor.setCreatedBy(1L);
            newVisitor = visitorRepository.save(newVisitor);
        }

        visit.setVisitor(newVisitor);
        visit.setCreatedBy(2L);
        visit.setVisitorHost(employee);
        visit.setVisitStartTime(LocalDateTime.now());
        Visit savedVisit = visitRepository.save(visit);

        visitResponseDto.setId(savedVisit.getVisitId());
        visitResponseDto.setVisitorEmail(savedVisit.getVisitor().getVisitorEmail());
        visitResponseDto.setVisitorName(savedVisit.getVisitor().getVisitorName());
        visitResponseDto.setVisitorOrganizationName(savedVisit.getVisitorOrganization().getOrganizationName());
        visitResponseDto.setVisitorHostEmail(savedVisit.getVisitorHost().getEmail());
        visitResponseDto.setVisitorPhoneNumber(savedVisit.getVisitor().getVisitorPhone());
        return visitResponseDto;
    }

    public List<VisitResponseDto> getAllVisits() {
        List<Visit> allActiveVisits = visitRepository.findAllByVisitEndTimeIsNull();
        return VisitConverter.toDtoList(allActiveVisits);
    }

    public void logoutVisitorById(Long visitorId) {
        Visit visit = visitRepository.findById(visitorId)
                .orElseThrow(() -> new IllegalArgumentException("No active visit found for the provided ID."));

        if (visit.getVisitEndTime() != null) {
            throw new IllegalStateException("Visitor has already been logged out.");
        }

        visit.setVisitEndTime(LocalDateTime.now());
        visit.setVisitorEndedBy(2L);
        visitRepository.save(visit);
    }

    public List<VisitResponseDto> getallvisitors() {
        List<Visit> allVisits = visitRepository.findAll();
        return VisitConverter.toDtoList(allVisits);
    }

}
