package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.dto.comand.permission.UpdatePermissionCommand;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;
import system.assistance.modules.credential.application.ports.in.permission.UpdatePermissionUseCase;

@Service
public class UpdatePermissionService implements UpdatePermissionUseCase {
    @Override
    public PermissionResult update(UpdatePermissionCommand command) {
        return null;
    }
}
