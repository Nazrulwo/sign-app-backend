package sc.se.softcodesign.db.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "checklists", schema = "softcode_sign_schema")
@Data
public class CheckList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long checkListEntryId;

    @Column(name = "check_list_desc", nullable = false)
    private String checkListDesc;

    @Column(name = "check_list_image")
    private String checkListImage;

    @Column(name = "active", nullable = false)
    private boolean active;

    @Column(name = "group_by_name")
    private String groupByName;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;
}
