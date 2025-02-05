package sc.se.softcodesign.db.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;


@Entity
@Data
@Table(name = "employee", schema = "softcode_sign_schema")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "employee_first_name")
    private String firstName;

    @Column(name = "employee_last_name")
    private String lastName;

    @Column(name = "employee_email")
    private String email;

    @Column(name = "is_active")
    private boolean isActive;

    @JsonIgnore
    @Column(name = "employee_pin", nullable = false, length = 4)
    @ToString.Exclude
    private String employeePin;

    @Column(name = "employee_logout_time")
    private LocalDateTime employeeLogoutTime;
}
