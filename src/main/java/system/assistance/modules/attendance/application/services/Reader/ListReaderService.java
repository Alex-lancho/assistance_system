package system.assistance.modules.attendance.application.services.Reader;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.ReaderApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.reader.ListReaderUseCase;
import system.assistance.modules.attendance.application.ports.out.ReaderRepositoryPort;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;

import java.util.List;

@Service
public class ListReaderService implements ListReaderUseCase {

    private final ReaderRepositoryPort readerRepositoryPort;

    public ListReaderService(ReaderRepositoryPort readerRepositoryPort) {
        this.readerRepositoryPort = readerRepositoryPort;
    }

    @Override
    public List<ReaderResponse> execute() {
        return readerRepositoryPort.findAll().stream().map(ReaderApplicationMapper::toResponse).toList();
    }
}
