package sc.se.softcodesign.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.db.entity.Visit;
import sc.se.softcodesign.db.entity.Visitor;
import sc.se.softcodesign.db.entity.VisitorOrganization;
import sc.se.softcodesign.db.repository.VisitRepository;
import sc.se.softcodesign.db.repository.VisitorRepository;
import sc.se.softcodesign.dto.request.VisitDto;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

        @Service
        @RequiredArgsConstructor
        @Slf4j

        public class VisitorService {
            private final VisitorRepository visitorRepository;
            private final VisitRepository visitRepository;

            public Visitor getOrCreateVisitor(VisitDto visitDto, VisitorOrganization visitorOrganization, Long createdBy) {
                return visitorRepository.findByVisitorEmail(visitDto.getVisitorEmail())
                        .orElseGet(() -> {
                            Visitor visitor = new Visitor();
                            visitor.setVisitorEmail(visitDto.getVisitorEmail());
                            visitor.setVisitorPhone(visitDto.getVisitorPhoneNumber());
                            visitor.setVisitorFirstName(visitDto.getVisitorFirstName());
                            visitor.setVisitorLastName(visitDto.getVisitorLastName());
                            visitor.setVisitorOrganization(visitorOrganization);
                            visitor.setCreatedBy(createdBy);
                            return visitorRepository.save(visitor);
                        });
            }

            public List<String> getVisitorsActiveOverHours(int hours) {
                LocalDateTime thresholdTime = LocalDateTime.now().minusHours(hours);

                List<Visit> overdueVisits = visitRepository.findOverdueVisitors(thresholdTime);

                if (overdueVisits.isEmpty()) {
                    log.info("No visitors found with more than {} hours of activity.", hours);
                } else {
                    log.info("{} visitors found with more than {} hours of activity.", overdueVisits.size(), hours);
                }

                return overdueVisits.stream()
                        .map(visit -> visit.getVisitor().getVisitorFirstName() + " " +
                                visit.getVisitor().getVisitorLastName() + " - " +
                                Duration.between(visit.getVisitStartTime(), LocalDateTime.now()).toHours() + " hours")
                        .toList();
            }
}
