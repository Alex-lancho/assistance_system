package system.assistance.modules.credential.infrastructure.in.web.dto.response.permission;

import java.time.LocalDateTime;
import java.util.UUID;

public record PermissionResponse(
        UUID id,
        String code,
        String name,
        String description,
        String module,
        String action,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
