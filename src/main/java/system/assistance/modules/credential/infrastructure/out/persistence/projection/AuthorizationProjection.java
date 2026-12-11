package system.assistance.modules.credential.infrastructure.out.persistence.projection;

public interface AuthorizationProjection {
    String getRoleName();
    String getPermissionCode();
    Boolean getPermissionActive();
}
