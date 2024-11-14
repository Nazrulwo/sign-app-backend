package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CheckListDto {

    @JsonProperty("checkListDesc")
    private String checkListDesc;

    @JsonProperty("checkListImage")
    private byte[] checkListImage;

    @JsonProperty("active")
    private boolean active;

    @JsonProperty("groupByName")
    private String groupByName;

    @JsonProperty("createdBy")
    private Long createdBy;
}
