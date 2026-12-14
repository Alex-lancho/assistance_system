package system.assistance.modules.credential.application.ports.out.user;

import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {

    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID userId);
    Optional<User> findByEmailForUpdate(String email);
    AuthUserResult findAuthorizationByUserId(User user);
}
