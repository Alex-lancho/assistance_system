package system.assistance.modules.credential.application.dto.result.user;

import java.util.List;
import java.util.UUID;

public record AuthUserResult(
        UUID userId,
        String email,
        List<String> roles,
        List<String> permissions
) {
}
