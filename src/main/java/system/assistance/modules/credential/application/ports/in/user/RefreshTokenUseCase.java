package system.assistance.modules.credential.application.ports.in.user;


import system.assistance.modules.credential.application.dto.result.user.LoginResult;

public interface RefreshTokenUseCase {
    LoginResult refresh(String refreshToken);
}
