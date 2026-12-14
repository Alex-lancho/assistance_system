package system.assistance.modules.credential.infrastructure.in.web.dto.response.login;

import java.util.Set;
import java.util.UUID;

public record MeResponse(
    UUID userId,
    String email,
    Set<String> roles,
    Set<String> permissions
) {
    public MeResponse {
        roles = Set.copyOf(roles);
        permissions = Set.copyOf(permissions);
    }
}
