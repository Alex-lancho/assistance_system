package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;

import java.util.List;

public interface ListPermissionUseCase {
    List<PermissionResult> findAll();
}
