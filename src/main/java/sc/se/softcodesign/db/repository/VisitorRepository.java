package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc.se.softcodesign.db.entity.Visitor;

import java.util.Optional;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    Optional<Visitor> findByVisitorEmail(String visitorEmail);
    Optional<Visitor> findByVisitorFirstNameAndVisitorLastName(String firstName, String lastName);
}
