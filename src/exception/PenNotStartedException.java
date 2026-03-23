package exception;

public class PenNotStartedException extends RuntimeException {
    public PenNotStartedException() {
        super("Pen must be started before writing. Call start() first.");
    }
}
