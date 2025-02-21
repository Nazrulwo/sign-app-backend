package sc.se.softcodesign.db.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "visit", schema = "softcode_sign_schema")
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long visitId;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "visitor_id", nullable = false)
    private Visitor visitor;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "visitor_organization_id")
    private VisitorOrganization visitorOrganization;

    @Column(name = "visit_start_time", nullable = false)
    private LocalDateTime visitStartTime;

    @Column(name = "visit_end_time")
    private LocalDateTime visitEndTime;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "visitor_host", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Employee visitorHost;

    @Column(name = "visitor_ended_by")
    private Long visitorEndedBy;
}