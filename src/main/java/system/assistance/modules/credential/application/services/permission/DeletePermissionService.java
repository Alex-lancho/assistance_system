package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.ports.in.permission.DeletePermissionUseCase;

import java.util.UUID;

@Service
public class DeletePermissionService implements DeletePermissionUseCase {
    @Override
    public void delete(UUID id) {

    }
}
