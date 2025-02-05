package sc.se.softcodesign.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.db.entity.Visitor;
import sc.se.softcodesign.db.entity.VisitorOrganization;
import sc.se.softcodesign.db.repository.VisitorRepository;
import sc.se.softcodesign.dto.request.VisitDto;

        @Service
        @RequiredArgsConstructor
        public class VisitorService {
            private final VisitorRepository visitorRepository;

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
}
