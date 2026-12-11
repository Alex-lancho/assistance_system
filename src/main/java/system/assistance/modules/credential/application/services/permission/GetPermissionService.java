package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;
import system.assistance.modules.credential.application.ports.in.permission.GetPermissionUseCase;

import java.util.UUID;

@Service
public class GetPermissionService implements GetPermissionUseCase{
    @Override
    public PermissionResult getById(UUID id) {
        return null;
    }
}
