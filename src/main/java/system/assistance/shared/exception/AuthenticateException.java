package system.assistance.shared.exception;

public abstract class AuthenticateException extends AppException{
    protected AuthenticateException(String message) {
        super(message);
    }

    protected AuthenticateException(String message, Throwable cause) {
        super(message, cause);
    }
}
