package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.BusinessRuleException;

public class ResourceNotFoundException extends BusinessRuleException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
