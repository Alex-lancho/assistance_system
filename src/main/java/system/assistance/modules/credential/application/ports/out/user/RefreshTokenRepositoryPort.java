package system.assistance.modules.credential.application.ports.out.user;

import system.assistance.modules.credential.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepositoryPort {
    RefreshToken save(RefreshToken refreshToken);
    Optional<RefreshToken> findByUserId(UUID userId);
    Optional<RefreshToken> findByTokenHashForUpdate(String tokenHash);
}
