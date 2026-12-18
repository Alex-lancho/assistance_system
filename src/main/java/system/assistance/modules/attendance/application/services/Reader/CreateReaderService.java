package system.assistance.modules.attendance.application.services.Reader;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.ReaderApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.reader.CreateReaderUseCase;
import system.assistance.modules.attendance.application.ports.out.ReaderRepositoryPort;
import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.reader.CreateReaderRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;

import java.util.UUID;

@Service
public class CreateReaderService implements CreateReaderUseCase {

    private final ReaderRepositoryPort readerRepositoryPort;

    public CreateReaderService(ReaderRepositoryPort readerRepositoryPort) {
        this.readerRepositoryPort = readerRepositoryPort;
    }

    @Override
    public ReaderResponse execute(CreateReaderRequest request) {
        Reader reader = new Reader();
        reader.setId(UUID.randomUUID());
        reader.setName(request.name());
        reader.setCode(request.code());
        reader.setStatus(request.status());
        reader.setAddress(request.address());
        reader.setType(request.type());

        Reader saved = readerRepositoryPort.save(reader);

        return ReaderApplicationMapper.toResponse(saved);
    }
}
