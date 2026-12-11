package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.BusinessRuleException;

public class InvalidCredentialsException extends BusinessRuleException {
    public InvalidCredentialsException(String message) {
        super(message);
    }

    public InvalidCredentialsException(String message, Throwable cause) {
        super(message, cause);
    }
}
