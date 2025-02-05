package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc.se.softcodesign.db.entity.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByEmployeePin(String pinCode);
    List<Employee> findTop3ByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}
