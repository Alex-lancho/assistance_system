package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.application.dto.comand.permission.UpdatePermissionCommand;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;

public interface UpdatePermissionUseCase {
    PermissionResult update(UpdatePermissionCommand command);
}
