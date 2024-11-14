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

    @Column(nullable = false)
    private String checkListDesc;

    @Column(name = "check_list_image_blob", columnDefinition = "bytea")
    private byte[] checkListImageBlob;

    @Column(nullable = false)
    private boolean active;

    @Column
    private String groupByName;

    @Column(nullable = false)
    private Long createdBy;
}
