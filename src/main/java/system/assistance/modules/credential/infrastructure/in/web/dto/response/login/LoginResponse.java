package system.assistance.modules.credential.infrastructure.in.web.dto.response.login;

import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;

public record LoginResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresIn,
        AuthUserResult user
) {
}
