package system.assistance.modules.credential.infrastructure.out.persistence.mapper;

import org.springframework.stereotype.Component;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.PermissionEntity;

@Component
public class PermissionPersistenceMapper {

    private PermissionPersistenceMapper() {
    }

    public static Permission toDomain(PermissionEntity entity) {

        if (entity == null) {
            return null;
        }

        return new Permission(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getDescription(),
                entity.getModule(),
                entity.getAction(),
                entity.getActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static PermissionEntity toEntity(Permission domain) {

        if (domain == null) {
            return null;
        }

        PermissionEntity entity = new PermissionEntity();

        entity.setId(domain.getId());
        entity.setCode(domain.getCode());
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setModule(domain.getModule());
        entity.setAction(domain.getAction());
        entity.setActive(domain.getActive());

        return entity;
    }
}
