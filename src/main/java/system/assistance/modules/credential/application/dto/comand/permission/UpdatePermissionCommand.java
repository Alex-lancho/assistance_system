package system.assistance.modules.credential.application.dto.comand.permission;

import java.time.LocalDateTime;
import java.util.UUID;

public record UpdatePermissionCommand(
        UUID id,
        String code,
        String name,
        String description,
        String module,
        String action,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
