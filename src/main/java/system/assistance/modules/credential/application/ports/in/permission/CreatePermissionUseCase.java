package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.application.dto.comand.permission.CreatePermissionCommand;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;

public interface CreatePermissionUseCase {
    PermissionResult create(CreatePermissionCommand command);
}
