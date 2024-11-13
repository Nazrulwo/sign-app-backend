package sc.se.softcodesign.api;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sc.se.softcodesign.dto.request.CheckListDto;
import sc.se.softcodesign.dto.response.CheckListResponseDto;
import sc.se.softcodesign.service.CheckListService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/checklist")
@RequiredArgsConstructor
public class CheckListApi {

    private final CheckListService checkListService;

    private static final String UPLOAD_DIR = "uploads/";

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

        String imagePath = null;

        if (checkListImage != null && !checkListImage.isEmpty()) {
            try {
                String filename = UUID.randomUUID() + "_" + checkListImage.getOriginalFilename();
                Path uploadPath = Paths.get(UPLOAD_DIR);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path filePath = uploadPath.resolve(filename);

                Files.copy(checkListImage.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                imagePath = filePath.toString();

            } catch (IOException e) {
                e.printStackTrace();
                return ResponseEntity.status(500).body(null);
            }
        }

        CheckListDto checkListDto = new CheckListDto();
        checkListDto.setCheckListDesc(checkListDesc);
        checkListDto.setCheckListImage(imagePath);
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
}
