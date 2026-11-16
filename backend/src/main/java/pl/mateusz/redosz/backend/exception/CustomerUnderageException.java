package pl.mateusz.redosz.backend.exception;

public class CustomerUnderageException extends RuntimeException {
    public CustomerUnderageException(String message) {
        super(message);
    }
}
