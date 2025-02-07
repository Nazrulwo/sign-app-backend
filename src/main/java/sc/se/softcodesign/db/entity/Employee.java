package sc.se.softcodesign.db.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;


@Entity
@Data
@Table(name = "employee", schema = "softcode_sign_schema")
@SQLDelete(sql = "UPDATE employee SET deleted_at = NOW() WHERE employee_id=?")
@Where(clause = "deleted_at IS NULL")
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
    @Column(name = "employee_pin", nullable = false)
    @ToString.Exclude
    private String employeePin;

    @Column(name = "employee_logout_time")
    private LocalDateTime employeeLogoutTime;
}
