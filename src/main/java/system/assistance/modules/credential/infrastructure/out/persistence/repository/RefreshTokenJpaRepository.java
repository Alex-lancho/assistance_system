package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RefreshTokenEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {
    List<RefreshTokenEntity> findByUserIdAndRevokedFalse(UUID userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RefreshTokenEntity> findByUserId(UUID userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RefreshTokenEntity> findByTokenHash(
            String tokenHash
    );

    boolean existsByIdAndUserIdAndRevokedFalseAndExpiresAtAfter(
            UUID id,
            UUID userId,
            LocalDateTime now
    );
}
