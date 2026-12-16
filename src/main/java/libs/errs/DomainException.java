package libs.errs;

public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super("Domain exception: " + message);
    }
}
