package sc.se.softcodesign.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import sc.se.softcodesign.dto.request.CheckListDto;

@EqualsAndHashCode(callSuper = false)
@Data
public class CheckListResponseDto extends CheckListDto {
    private Long checkListEntryId;
}
