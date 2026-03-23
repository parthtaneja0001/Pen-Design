package strategy.startclose;

public class ClickStrategy implements StartCloseStrategy {
    @Override
    public void start() {
        System.out.println("Pen clicked open");
    }

    @Override
    public void close() {
        System.out.println("Pen clicked shut");
    }
}
