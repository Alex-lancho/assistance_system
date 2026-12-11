package system.assistance.modules.credential.infrastructure.in.web.dto.mapper;

import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.login.LoginRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.LoginResponse;

public final class LoginWebMapper {

    public static LoginCommand toCommand(LoginRequest request) {

        return new LoginCommand(
                request.email(),
                request.password()
        );
    }

    public static LoginResponse toResponse(LoginResult result) {

        return new LoginResponse(
                result.accessToken(),
                result.refreshToken(),
                result.tokenType(),
                result.expiresIn(),
                result.user()
        );
    }
}
