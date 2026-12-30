package exception;

public class NoSupplierAvailableException extends Exception {
    public NoSupplierAvailableException(String message) {
    super(message);
  }
    public NoSupplierAvailableException(String message, Throwable cause) {
        super(message,cause);
    }
}
