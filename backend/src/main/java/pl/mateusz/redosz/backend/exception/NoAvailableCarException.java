package pl.mateusz.redosz.backend.exception;

public class NoAvailableCarException extends RuntimeException {
    public NoAvailableCarException(String message) {
        super(message);
    }
}
