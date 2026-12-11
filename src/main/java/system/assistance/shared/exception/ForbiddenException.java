package system.assistance.shared.exception;

public abstract class ForbiddenException extends AppException{

    protected ForbiddenException(String message) {
        super(message);
    }

    protected ForbiddenException(
            String message,
            Throwable cause
    ) {
        super(message, cause);
    }
}
