package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.dto.comand.permission.CreatePermissionCommand;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;
import system.assistance.modules.credential.application.ports.in.permission.CreatePermissionUseCase;

@Service
public class CreatePermissionService implements CreatePermissionUseCase {
    @Override
    public PermissionResult create(CreatePermissionCommand command) {
        return null;
    }
}
