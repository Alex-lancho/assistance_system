package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Reader;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReaderRepositoryPort {
    Reader save(Reader reader);

    Optional<Reader> findById(UUID readerId);

    List<Reader> findAll();

    Optional<Reader> findByCode(String code);

    boolean existsByCode(String code);
}
