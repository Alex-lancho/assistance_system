package system.assistance.modules.credential.infrastructure.out.persistence.mapper;

import org.springframework.stereotype.Component;
import system.assistance.modules.credential.domain.model.RefreshToken;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RefreshTokenEntity;

@Component
public class RefreshTokenPersistenceMapper {
    private RefreshTokenPersistenceMapper() {
    }

    public RefreshToken toDomain(RefreshTokenEntity entity) {
        if (entity == null) {
            return null;
        }

        return new RefreshToken(
                entity.getId(),
                entity.getUserId(),
                entity.getTokenHash(),
                entity.getExpiresAt(),
                entity.getRevoked(),
                entity.getCreatedAt()
        );
    }

    public RefreshTokenEntity toEntity(RefreshToken domain) {
        if (domain == null) {
            return null;
        }

        RefreshTokenEntity entity = new RefreshTokenEntity();

        entity.setId(domain.getId());
        entity.setUserId(domain.getUserId());
        entity.setTokenHash(domain.getTokenHash());
        entity.setExpiresAt(domain.getExpiresAt());
        entity.setRevoked(domain.getRevoked());

        return entity;
    }
}
