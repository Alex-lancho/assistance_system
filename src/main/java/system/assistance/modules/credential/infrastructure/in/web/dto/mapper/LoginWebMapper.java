package system.assistance.modules.credential.infrastructure.in.web.dto.mapper;

import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.login.LoginRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.LoginResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.MeResponse;

import java.util.Set;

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

    public static MeResponse toMeResponse(AuthUserResult result) {

        return new MeResponse(
                result.userId(),
                result.email(),
                Set.copyOf(result.roles()),
                Set.copyOf(result.permissions())
        );
    }
}
