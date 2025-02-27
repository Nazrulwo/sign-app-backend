package sc.se.softcodesign.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import sc.se.softcodesign.service.EmailService;
import sc.se.softcodesign.service.VisitorService;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class VisitScheduler {

    private final VisitorService visitorService;
    private final EmailService emailService;
    private static final int HOURS = 8;

    /**
     * Runs every day at 7 AM to check visitors who have been active for over 24 hours.
     */
    @Scheduled(cron = "0 0 7 * * ?", zone = "Europe/Stockholm")
    public void checkOverdueVisitors() {
        log.info("Running overdue visitor check at {}", LocalDateTime.now());

        List<String> visitorDetails = visitorService.getVisitorsActiveOverHours(HOURS);

        if (!visitorDetails.isEmpty()) {
            emailService.sendVisitorAlert(visitorDetails, HOURS);
            log.info("Overdue visitor alert sent to admin.");
        }
    }
}
