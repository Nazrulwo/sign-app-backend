package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.db.entity.VisitorOrganization;
import sc.se.softcodesign.db.repository.VisitorOrganizationRepository;

@Service
@RequiredArgsConstructor
public class VisitorOrganizationService {
    private final VisitorOrganizationRepository visitorOrganizationRepository;

    public VisitorOrganization getOrCreateVisitorOrganization(String organizationName, Long createdBy) {
        return visitorOrganizationRepository
                .findByOrganizationNameContainingIgnoreCase(organizationName)
                .orElseGet(() -> {
                    VisitorOrganization visitorOrganization = new VisitorOrganization();
                    visitorOrganization.setOrganizationName(organizationName);
                    visitorOrganization.setCreatedBy(createdBy);
                    return visitorOrganizationRepository.save(visitorOrganization);
                });
    }
}
