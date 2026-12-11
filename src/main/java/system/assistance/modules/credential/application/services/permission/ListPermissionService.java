package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.dto.result.permission.PermissionResult;
import system.assistance.modules.credential.application.ports.in.permission.ListPermissionUseCase;

import java.util.List;

@Service
public class ListPermissionService implements ListPermissionUseCase {
    @Override
    public List<PermissionResult> findAll() {
        return List.of();
    }
}
