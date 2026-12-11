package system.assistance.modules.credential.infrastructure.out.persistence.mapper;

import org.springframework.stereotype.Component;
import system.assistance.modules.credential.domain.model.User;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.UserEntity;

@Component
public class UserPersistenceMapper {

    private UserPersistenceMapper() {
    }

    public static User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }

        return new User(
                entity.getId(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getState(),
                entity.getPersonId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static UserEntity toEntity(User domain) {
        if (domain == null) {
            return null;
        }

        UserEntity entity = new UserEntity();

        entity.setId(domain.getId());
        entity.setEmail(domain.getEmail());
        entity.setPassword(domain.getPassword());
        entity.setState(domain.getState());
        entity.setPersonId(domain.getPersonId());

        return entity;
    }
}
