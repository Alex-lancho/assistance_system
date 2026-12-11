package system.assistance.modules.credential.infrastructure.out.persistence.mapper;

import org.springframework.stereotype.Component;
import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RoleEntity;

@Component
public class RolePersistenceMapper {
    private RolePersistenceMapper() {
    }

    public static Role toDomain(RoleEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Role(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static RoleEntity toEntity(Role domain) {
        if (domain == null) {
            return null;
        }

        RoleEntity entity = new RoleEntity();

        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setActive(domain.getActive());

        return entity;
    }
}
