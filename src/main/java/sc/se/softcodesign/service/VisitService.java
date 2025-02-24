package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sc.se.softcodesign.converter.VisitConverter;
import sc.se.softcodesign.db.annotations.EnableDeletedFilter;
import sc.se.softcodesign.db.entity.Employee;
import sc.se.softcodesign.db.entity.Visit;
import sc.se.softcodesign.db.entity.Visitor;
import sc.se.softcodesign.db.entity.VisitorOrganization;
import sc.se.softcodesign.db.repository.EmployeeRepository;
import sc.se.softcodesign.db.repository.VisitRepository;
import sc.se.softcodesign.db.repository.VisitorOrganizationRepository;
import sc.se.softcodesign.db.repository.VisitorRepository;
import sc.se.softcodesign.dto.response.BasicEmployeeDto;
import sc.se.softcodesign.dto.request.VisitDto;
import sc.se.softcodesign.dto.response.VisitResponseDto;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VisitService {

    private final VisitorOrganizationRepository visitorOrganizationRepository;
    private final VisitRepository visitRepository;
    private final VisitorRepository visitorRepository;
    private final EmployeeRepository employeeRepository;
    private final EmailService emailService;

    public VisitResponseDto createVisit(VisitDto visitDto) {
        Employee employee = employeeRepository.findById(visitDto.getVisitorHostId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee email"));

        if (!employee.isActive()) {
            throw new IllegalStateException("The specified employee is inactive and cannot host a visit.");
        }

        VisitResponseDto visitResponseDto = new VisitResponseDto();
        Visit visit = new Visit();
        final VisitorOrganization visitorOrganization;
        if (visitDto.getVisitorOrganizationName() != null) {
            visitorOrganization = visitorOrganizationRepository
                    .findByOrganizationNameIgnoreCase(visitDto.getVisitorOrganizationName())
                    .orElseGet(() -> {
                        VisitorOrganization newOrganization = new VisitorOrganization();
                        newOrganization.setOrganizationName(visitDto.getVisitorOrganizationName());
                        newOrganization.setCreatedBy(0L);
                        return visitorOrganizationRepository.save(newOrganization);
                    });

            visit.setVisitorOrganization(visitorOrganization);
        } else {
            visitorOrganization = null;
        }

        Visitor newVisitor = visitorRepository.findByVisitorFirstNameAndVisitorLastName(
                visitDto.getVisitorFirstName(), visitDto.getVisitorLastName()
        ).orElseGet(() -> createNewVisitor(visitDto, visitorOrganization));

        visit.setVisitor(newVisitor);
        visit.setCreatedBy(0L);
        visit.setVisitorHost(employee);
        visit.setVisitStartTime(LocalDateTime.now());
        visit.setVisitEndTime(null);
        Visit savedVisit = visitRepository.save(visit);

        emailService.sendVisitorRegistrationNotification(
                savedVisit.getVisitorHost().getEmail(),
                savedVisit.getVisitor().getVisitorFirstName(),
                savedVisit.getVisitor().getVisitorLastName()
        );

        visitResponseDto.setId(savedVisit.getVisitId());
        visitResponseDto.setVisitorEmail(savedVisit.getVisitor().getVisitorEmail());
        visitResponseDto.setVisitorFirstName(savedVisit.getVisitor().getVisitorFirstName());
        visitResponseDto.setVisitorLastName(savedVisit.getVisitor().getVisitorLastName());
        if(savedVisit.getVisitorOrganization() != null){
            visitResponseDto.setVisitorOrganizationName(savedVisit.getVisitorOrganization().getOrganizationName());
        }
        visitResponseDto.setVisitorHostEmail(savedVisit.getVisitorHost().getEmail());
        visitResponseDto.setVisitorPhoneNumber(savedVisit.getVisitor().getVisitorPhone());
        return visitResponseDto;
    }

    private Visitor createNewVisitor(VisitDto visitDto, VisitorOrganization visitorOrganization) {
        Visitor visitor = new Visitor();
        visitor.setVisitorEmail(visitDto.getVisitorEmail());
        visitor.setVisitorPhone(visitDto.getVisitorPhoneNumber());
        visitor.setVisitorFirstName(visitDto.getVisitorFirstName());
        visitor.setVisitorLastName(visitDto.getVisitorLastName());
        visitor.setVisitorOrganization(visitorOrganization);
        visitor.setCreatedBy(0L);
        return visitorRepository.save(visitor);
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

    public List<VisitResponseDto> getAllVisitors() {
        List<Visit> allVisits = visitRepository.findAll();
        return VisitConverter.toDtoList(allVisits);
    }

    @EnableDeletedFilter(Employee.class)
    public List<BasicEmployeeDto> findEmployeesByName(String name) {
        return employeeRepository.findTop3ByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
                .stream()
                .map(employee -> new BasicEmployeeDto(employee.getEmployeeId(), employee.getFirstName(), employee.getLastName()))
                .toList()
                ;
    }


}
