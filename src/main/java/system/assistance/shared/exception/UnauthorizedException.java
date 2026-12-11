package system.assistance.shared.exception;

public abstract class UnauthorizedException extends AppException {

    protected UnauthorizedException(String message) {
        super(message);
    }

    protected UnauthorizedException(
            String message,
            Throwable cause
    ) {
        super(message, cause);
    }
}
