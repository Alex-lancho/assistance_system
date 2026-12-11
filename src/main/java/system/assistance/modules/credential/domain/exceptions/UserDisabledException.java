package system.assistance.modules.credential.domain.exceptions;

import system.assistance.shared.exception.BusinessRuleException;

public class UserDisabledException extends BusinessRuleException {
    public UserDisabledException(String message) {
        super(message);
    }

    public UserDisabledException(String message, Throwable cause) {
        super(message, cause);
    }
}
