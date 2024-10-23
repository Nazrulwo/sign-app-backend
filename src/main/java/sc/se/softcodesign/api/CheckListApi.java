package sc.se.softcodesign.api;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sc.se.softcodesign.dto.request.CheckListDto;
import sc.se.softcodesign.dto.response.CheckListResponseDto;
import sc.se.softcodesign.service.CheckListService;

import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("/checklist")
@RequiredArgsConstructor
public class CheckListApi {
    private final CheckListService checkListService;

    @PostMapping("/create")
    public ResponseEntity<CheckListResponseDto> createCheckList(
            @RequestParam("checkListDesc") String checkListDesc,
            @RequestParam(value = "checkListImage", required = false) MultipartFile checkListImage,
            @RequestParam("active") boolean active,
            @RequestParam("groupByName") String groupByName,
            @RequestParam("createdBy") Long createdBy) {

        CheckListDto checkListDto = new CheckListDto();
        checkListDto.setCheckListDesc(checkListDesc);
        checkListDto.setActive(active);
        checkListDto.setGroupByName(groupByName);
        checkListDto.setCreatedBy(createdBy);

        if (checkListImage != null && !checkListImage.isEmpty()) {
            try {
                byte[] imageBytes = checkListImage.getBytes();
                String base64Image = Base64.getEncoder().encodeToString(imageBytes);
                checkListDto.setCheckListImage(base64Image);
            } catch (Exception e) {
                return ResponseEntity.badRequest().build();
            }
        }

        return ResponseEntity.ok(checkListService.createCheckList(checkListDto));
    }

    @GetMapping("/getallchecklists")
    public ResponseEntity<List<CheckListResponseDto>> getAllCheckLists() {
        return ResponseEntity.ok(checkListService.getAllCheckLists());
    }
}
