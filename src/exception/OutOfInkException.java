package exception;

public class OutOfInkException extends RuntimeException {
    public OutOfInkException() {
        super("Pen is out of ink. Please refill.");
    }
}
