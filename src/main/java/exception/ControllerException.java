package exception;

public class ControllerException extends Exception {
    public ControllerException(String message) {
        super(message);
    }
    public ControllerException(String message, Throwable origin) {
        super(message, origin);
    }
}
