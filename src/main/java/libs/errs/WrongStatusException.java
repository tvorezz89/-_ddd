package libs.errs;

public class WrongStatusException extends DomainException {
    public WrongStatusException(String status) {
        super("Wrong status. Status must be " + status);
    }
}
