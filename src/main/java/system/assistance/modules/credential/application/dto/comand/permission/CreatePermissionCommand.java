package system.assistance.modules.credential.application.dto.comand.permission;

public record CreatePermissionCommand(
        String code,
        String name,
        String description,
        String module,
        String action,
        Boolean active
){}
