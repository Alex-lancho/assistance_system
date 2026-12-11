package system.assistance.modules.credential.application.ports.out.user;

import system.assistance.modules.credential.domain.model.User;

import java.time.Duration;


public interface JwtPort {

    String generateAccessToken(User user);
    String generateRefreshToken();

    Duration accessTokenExpiration();

    Duration refreshTokenExpiration();
}
