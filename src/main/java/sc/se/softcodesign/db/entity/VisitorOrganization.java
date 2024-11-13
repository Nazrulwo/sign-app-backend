package sc.se.softcodesign.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "visitor_organization", schema = "softcode_sign_schema")
public class VisitorOrganization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long organizationId;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "organization_name", nullable = false)
    private String organizationName;

    @Column(name = "organization_email")
    private String organizationEmail;

    @Column(name = "organization_phone")
    private String organizationPhone;
}
