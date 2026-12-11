package system.assistance.modules.credential.application.ports.in.permission;

import java.util.UUID;

public interface DeletePermissionUseCase {
    void delete(UUID id);
}
