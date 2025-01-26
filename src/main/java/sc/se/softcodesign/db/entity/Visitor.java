package sc.se.softcodesign.db.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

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

    @Column(name = "visitor_first_name", nullable = true)
    private String visitorFirstName;

    @Column(name = "visitor_last_name", nullable = true)
    private String visitorLastName;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "visitor_organization_id", nullable = false)
    private VisitorOrganization visitorOrganization;

    @Column(name = "visitor_phone", nullable = false)
    private String visitorPhone;

    @Column(name = "visitor_email", nullable = false)
    private String visitorEmail;

    @Column(name = "active", nullable = false)
    private boolean active;

    @OneToMany(mappedBy = "visitor", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    private List<Visit> visitList;

}
