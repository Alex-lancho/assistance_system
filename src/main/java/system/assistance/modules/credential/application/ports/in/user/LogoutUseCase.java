package system.assistance.modules.credential.application.ports.in.user;

public interface LogoutUseCase {
    void logout(String refreshToken);
}
