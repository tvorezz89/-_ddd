package libs.errs;

public class NoAvailableCourierException extends DomainException {
    public NoAvailableCourierException() {
        super("No available courier.");
    }
}
