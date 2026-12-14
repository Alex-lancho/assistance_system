package system.assistance.modules.credential.infrastructure.in.web.dto.request.login;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RefreshTokenRequest(
    @NotBlank(message = "El refresh token es obligatorio")
    @Size(max = 512, message = "Refresh token inválido")
    String refreshToken
) {
}
