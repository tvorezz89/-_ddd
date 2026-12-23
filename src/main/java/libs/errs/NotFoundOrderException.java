package libs.errs;

import java.util.UUID;

public class NotFoundOrderException extends RuntimeException {
    public NotFoundOrderException(UUID id) {
        super("Not found order id = " + id);
    }
}
