package sc.se.softcodesign.db.repository;

import org.springframework.data.repository.CrudRepository;
import sc.se.softcodesign.db.entity.VisitorOrganization;

import java.util.Optional;

public interface VisitorOrganizationRepository extends CrudRepository<VisitorOrganization, Integer> {
    Optional<VisitorOrganization> findByOrganizationNameContainingIgnoreCase(String organizationName);
}
