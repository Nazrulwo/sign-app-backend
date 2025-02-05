package sc.se.softcodesign.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import sc.se.softcodesign.db.entity.Visit;
import sc.se.softcodesign.db.repository.VisitRepository;
import sc.se.softcodesign.service.EmailService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class VisitScheduler {

    private final VisitRepository visitRepository;
    private final EmailService emailService;

    @Scheduled(fixedRate = 300000)
    public void checkOverdueVisitors() {
        LocalDateTime eightHoursAgo = LocalDateTime.now().minusHours(8);
        List<Visit> overdueVisitors = visitRepository.findOverdueVisitors(eightHoursAgo);

        if (!overdueVisitors.isEmpty()) {
            List<String> visitorDetails = overdueVisitors.stream()
                    .map(v -> "Visitor: " + v.getVisitor().getVisitorFirstName() + " " +
                            v.getVisitor().getVisitorLastName() +
                            ", Email: " + v.getVisitor().getVisitorEmail())
                    .collect(Collectors.toList());

            emailService.sendVisitorAlert(visitorDetails);
        }
    }
}
