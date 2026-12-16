package exception;

public class InvalidTimesheetException extends RuntimeException {

    public InvalidTimesheetException(String message) {
        super(message);
    }
}