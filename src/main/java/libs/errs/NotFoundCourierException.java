package libs.errs;

import java.util.UUID;

public class NotFoundCourierException extends RuntimeException {
    public NotFoundCourierException(UUID id) {
        super("Not found courier id = " + id);
    }
}
