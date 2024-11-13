package sc.se.softcodesign.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "visitor", schema = "softcode_sign_schema")
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visitorId;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "visitor_name", nullable = false)
    private String visitorName;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "visitor_organization_id", nullable = false)
    private VisitorOrganization visitorOrganization;

    @Column(name = "visitor_phone", nullable = false)
    private String visitorPhone;

    @Column(name = "visitor_email", nullable = false)
    private String visitorEmail;
}