package system.assistance.modules.credential.application.ports.out.permission;

import system.assistance.modules.credential.domain.model.Permission;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PermissionRepositoryPort {
    Permission save(Permission permission);

    Optional<Permission> findById(UUID id);

    List<Permission> findAll();

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, UUID id);

    void delete(Permission permission);
}
