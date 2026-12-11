package system.assistance.modules.credential.application.dto.result.user;

public record LoginResult(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresIn,
        AuthUserResult user
) {
}
