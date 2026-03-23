package exception;

public class PenNotStartedException extends RuntimeException {
    public PenNotStartedException() {
        super("Cannot write, pen is not started");
    }
}
