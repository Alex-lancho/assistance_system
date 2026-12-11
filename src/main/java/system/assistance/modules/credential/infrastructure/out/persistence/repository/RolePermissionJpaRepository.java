package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RolePermissionEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RolePermissionJpaRepository extends JpaRepository<RolePermissionEntity, UUID> {

    List<RolePermissionEntity> findByRole_Id(UUID roleId);

    List<RolePermissionEntity> findByPermission_Id(UUID permissionId);

    Optional<RolePermissionEntity> findByRole_IdAndPermission_Id(
            UUID roleId,
            UUID permissionId
    );

    boolean existsByRole_IdAndPermission_Id(
            UUID roleId,
            UUID permissionId
    );

    void deleteByRole_IdAndPermission_Id(
            UUID roleId,
            UUID permissionId
    );
}
