package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sc.se.softcodesign.db.entity.Visit;

import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Long> {


    List<Visit> findAllByVisitEndTimeIsNull();


}
