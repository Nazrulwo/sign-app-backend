package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc.se.softcodesign.db.entity.CheckList;

public interface CheckListRepository extends JpaRepository<CheckList, Long> {
}
