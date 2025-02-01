package sc.se.softcodesign.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sc.se.softcodesign.dto.request.CheckListDto;
import sc.se.softcodesign.dto.response.CheckListResponseDto;
import sc.se.softcodesign.db.entity.CheckList;
import sc.se.softcodesign.db.repository.CheckListRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CheckListService {

    private final CheckListRepository checkListRepository;

    public CheckListResponseDto createCheckList(CheckListDto checkListDto) {
        CheckList checkList = new CheckList();
        checkList.setCheckListDesc(checkListDto.getCheckListDesc());
        checkList.setActive(checkListDto.isActive());
        checkList.setGroupByName(checkListDto.getGroupByName());
        checkList.setCreatedBy(checkListDto.getCreatedBy());

        checkList.setCheckListImageBlob(checkListDto.getCheckListImage());

        CheckList savedCheckList = checkListRepository.save(checkList);
        return mapToResponseDto(savedCheckList);
    }

    public List<CheckListResponseDto> getAllCheckLists() {
        List<CheckList> checkLists = checkListRepository.findAll();
        return checkLists.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public boolean deleteCheckList(Long id) {
        if (checkListRepository.existsById(id)) {
            checkListRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private CheckListResponseDto mapToResponseDto(CheckList checkList) {
        CheckListResponseDto responseDto = new CheckListResponseDto();
        responseDto.setCheckListEntryId(checkList.getCheckListEntryId());
        responseDto.setCheckListDesc(checkList.getCheckListDesc());
        responseDto.setCheckListImage(checkList.getCheckListImageBlob());
        responseDto.setActive(checkList.isActive());
        responseDto.setGroupByName(checkList.getGroupByName());
        responseDto.setCreatedBy(checkList.getCreatedBy());
        return responseDto;
    }
}
