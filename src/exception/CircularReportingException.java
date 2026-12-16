package exception;

public class CircularReportingException extends RuntimeException {

    public CircularReportingException(String message) {
        super(message);
    }
}