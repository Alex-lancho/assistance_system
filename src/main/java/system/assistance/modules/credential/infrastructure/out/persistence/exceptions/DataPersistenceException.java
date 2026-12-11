package system.assistance.modules.credential.infrastructure.out.persistence.exceptions;

import system.assistance.shared.exception.PersistenceException;

public class DataPersistenceException extends PersistenceException {
    public DataPersistenceException(String message) {
        super(message);
    }

    public DataPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
