package sc.se.softcodesign.api;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sc.se.softcodesign.dto.request.CheckListDto;
import sc.se.softcodesign.dto.response.CheckListResponseDto;
import sc.se.softcodesign.service.CheckListService;

import java.io.IOException;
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
            @RequestParam("createdBy") String createdBy) {

        int createdById;
        try {
            createdById = Integer.parseInt(createdBy);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(null);
        }

        byte[] imageBytes = null;

        if (checkListImage != null && !checkListImage.isEmpty()) {
            try {
                imageBytes = checkListImage.getBytes();
            } catch (IOException e) {
                e.printStackTrace();
                return ResponseEntity.status(500).body(null);
            }
        }

        CheckListDto checkListDto = new CheckListDto();
        checkListDto.setCheckListDesc(checkListDesc);
        checkListDto.setCheckListImage(imageBytes);
        checkListDto.setActive(active);
        checkListDto.setGroupByName(groupByName);
        checkListDto.setCreatedBy((long) createdById);

        CheckListResponseDto responseDto = checkListService.createCheckList(checkListDto);

        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/getallchecklists")
    public ResponseEntity<List<CheckListResponseDto>> getAllCheckLists() {
        return ResponseEntity.ok(checkListService.getAllCheckLists());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCheckList(@PathVariable Long id) {
        boolean isDeleted = checkListService.deleteCheckList(id);
        if (isDeleted) {
            return ResponseEntity.ok("Checklist item deleted successfully.");
        } else {
            return ResponseEntity.status(404).body("Checklist item not found.");
        }
    }
}
