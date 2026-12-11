package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import system.assistance.modules.credential.application.ports.out.permission.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.PermissionPersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.PermissionJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PermissionPersistenceAdapter implements PermissionRepositoryPort {

    private final PermissionJpaRepository permissionJpaRepository;
    private final PermissionPersistenceMapper permissionPersistenceMapper;

    public PermissionPersistenceAdapter(
        PermissionJpaRepository permissionJpaRepository,
        PermissionPersistenceMapper permissionPersistenceMapper
    ) {
        this.permissionJpaRepository = permissionJpaRepository;
        this.permissionPersistenceMapper = permissionPersistenceMapper;
    }

    @Override
    public Permission save(Permission permission) {
        return null;
    }

    @Override
    public Optional<Permission> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<Permission> findAll() {
        return List.of();
    }

    @Override
    public boolean existsByCode(String code) {
        return false;
    }

    @Override
    public boolean existsByCodeAndIdNot(String code, UUID id) {
        return false;
    }

    @Override
    public void delete(Permission permission) {

    }
}
