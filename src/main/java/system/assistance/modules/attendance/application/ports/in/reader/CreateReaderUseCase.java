package system.assistance.modules.attendance.application.ports.in.reader;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.reader.CreateReaderRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;

public interface CreateReaderUseCase {
    ReaderResponse execute(CreateReaderRequest request);
}
