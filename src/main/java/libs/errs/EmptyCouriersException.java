package libs.errs;

public class EmptyCouriersException extends DomainException {
    public EmptyCouriersException() {
        super("Empty couriers.");
    }
}
