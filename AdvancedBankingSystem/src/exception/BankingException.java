package exception;

public class BankingException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    // Constructor with error message
    public BankingException(String message) {
        super(message);
    }

    // Constructor with error message and cause
    public BankingException(String message, Throwable cause) {
        super(message, cause);
    }
}