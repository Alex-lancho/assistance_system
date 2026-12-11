package system.assistance.modules.credential.infrastructure.in.web.dto.request.permission;

public record UpdatePermissionCommand(
        String code,
        String name,
        String description,
        String module,
        String action,
        Boolean active
) {
}
