package system.assistance.modules.attendance.application.exception;

import system.assistance.shared.exception.ConflictException;

public class ResourceConflictException extends ConflictException {
    public ResourceConflictException(String message) {
        super(message);
    }

    public ResourceConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
