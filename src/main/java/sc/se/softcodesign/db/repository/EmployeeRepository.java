package sc.se.softcodesign.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc.se.softcodesign.db.entity.Employee;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByEmployeePin(String pinCode);
}
