package sc.se.softcodesign.converter;
import org.modelmapper.ModelMapper;
import sc.se.softcodesign.db.entity.CheckList;
import sc.se.softcodesign.dto.request.CheckListDto;
import sc.se.softcodesign.dto.response.CheckListResponseDto;

public class CheckListConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    private CheckListConverter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static CheckListResponseDto toDto(CheckList checkList) {
        return modelMapper.map(checkList, CheckListResponseDto.class);
    }

    public static CheckList toEntity(CheckListDto dto) {
        return modelMapper.map(dto, CheckList.class);
    }
}
