package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sc.se.softcodesign.db.entity.Visit;
import java.time.LocalDateTime;
import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Long> {


    List<Visit> findAllByVisitEndTimeIsNull();
    @Query("SELECT v FROM Visit v WHERE v.visitEndTime IS NULL AND v.visitStartTime <= :eightHoursAgo")
    List<Visit> findOverdueVisitors(LocalDateTime eightHoursAgo);

}
