package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.ReaderEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.ReaderType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReaderJpaRepository extends JpaRepository<ReaderEntity, UUID> {

    Optional<ReaderEntity> findByCode(String code);

    boolean existsByCode(String code);

    List<ReaderEntity> findByStatus(Boolean status);

    List<ReaderEntity> findByType(ReaderType type);

    List<ReaderEntity> findByStatusAndType(
            Boolean status,
            ReaderType type
    );
}
