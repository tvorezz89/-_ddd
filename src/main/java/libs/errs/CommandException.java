package libs.errs;

public class CommandException extends RuntimeException {
    public CommandException(String message) {
        super("Command exception: " + message);
    }
}
