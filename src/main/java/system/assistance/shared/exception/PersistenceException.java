package system.assistance.shared.exception;

public class PersistenceException extends AppException {

    protected PersistenceException(String message) {

        super(message);
    }

    protected PersistenceException(String message, Throwable cause) {

        super(message, cause);
    }
}
