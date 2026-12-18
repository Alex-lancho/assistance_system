package system.assistance.modules.attendance.application.ports.in.reader;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;

import java.util.List;

public interface ListReaderUseCase {
    List<ReaderResponse> execute();
}
