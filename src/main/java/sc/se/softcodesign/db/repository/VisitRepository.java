package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc.se.softcodesign.db.entity.Visit;

public interface VisitRepository extends JpaRepository<Visit, Long> {
}
