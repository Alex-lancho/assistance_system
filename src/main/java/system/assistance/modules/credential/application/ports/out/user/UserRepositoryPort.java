package system.assistance.modules.credential.application.ports.out.user;

import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.domain.model.User;

import java.util.Optional;

public interface UserRepositoryPort {

    Optional<User> findByEmail(String email);

    AuthUserResult findAuthorizationByUserId(User user);
}
