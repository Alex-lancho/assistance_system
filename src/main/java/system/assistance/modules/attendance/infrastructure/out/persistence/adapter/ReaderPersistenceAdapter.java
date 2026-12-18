package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.ReaderRepositoryPort;
import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.ReaderEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.ReaderPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.ReaderJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ReaderPersistenceAdapter implements ReaderRepositoryPort {

    private final ReaderJpaRepository readerJpaRepository;

    public ReaderPersistenceAdapter(ReaderJpaRepository readerJpaRepository) {
        this.readerJpaRepository = readerJpaRepository;
    }

    @Override
    public Reader save(Reader reader) {
        ReaderEntity entity = ReaderPersistenceMapper.toEntity(reader);
        ReaderEntity saved = readerJpaRepository.save(entity);

        return ReaderPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Reader> findById(UUID readerId) {
        return readerJpaRepository
                .findById(readerId)
                .map(ReaderPersistenceMapper::toDomain);
    }

    @Override
    public List<Reader> findAll() {
        return readerJpaRepository.findAll()
                .stream()
                .map(ReaderPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Reader> findByCode(String code) {
        return readerJpaRepository
                .findByCode(code)
                .map(ReaderPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByCode(String code) {
        return readerJpaRepository.existsByCode(code);
    }
}
