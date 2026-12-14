package system.assistance.modules.credential.application.ports.out.user;

public interface RefreshTokenHasherPort {
    String hash(String refreshToken);
}
