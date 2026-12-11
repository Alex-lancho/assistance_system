package system.assistance.shared.exception;

public abstract class NotFoundException extends AppException {

    protected NotFoundException(String message) {
        super(message);
    }

    protected NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
