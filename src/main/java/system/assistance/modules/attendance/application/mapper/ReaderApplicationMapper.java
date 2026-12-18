package system.assistance.modules.attendance.application.mapper;

import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;

public class ReaderApplicationMapper {

    public static ReaderResponse toResponse(Reader reader) {

        return new ReaderResponse(
                reader.getId(),
                reader.getName(),
                reader.getCode(),
                reader.getStatus(),
                reader.getAddress(),
                reader.getType()
        );
    }
}
