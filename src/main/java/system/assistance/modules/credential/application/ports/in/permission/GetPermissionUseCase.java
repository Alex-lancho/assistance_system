package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;

import java.util.UUID;

public interface GetPermissionUseCase {
    PermissionResult getById(UUID id);
}
