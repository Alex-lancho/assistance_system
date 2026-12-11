package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RefreshTokenEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {
    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);

    Optional<RefreshTokenEntity> findByUserId(UUID userId);

    List<RefreshTokenEntity> findByUserIdAndRevokedFalse(UUID userId);

    boolean existsByTokenHash(String tokenHash);
}
