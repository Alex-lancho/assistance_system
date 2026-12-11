package system.assistance.modules.credential.infrastructure.in.web.dto.request.login;

public record LoginRequest(
        String email,
        String password
) {
}
