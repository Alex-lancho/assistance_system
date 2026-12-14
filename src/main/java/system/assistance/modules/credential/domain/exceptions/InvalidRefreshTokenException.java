package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.AuthenticateException;

public final class InvalidRefreshTokenException extends AuthenticateException {

    public InvalidRefreshTokenException() {
        super("Refresh token inválido o expirado");
    }

    public InvalidRefreshTokenException(String message) {
        super(message);
    }

    public InvalidRefreshTokenException(
            String message,
            Throwable cause
    ) {
        super(message, cause);
    }
}
