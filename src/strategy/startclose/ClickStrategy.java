package strategy.startclose;

public class ClickStrategy implements StartCloseStrategy {
    @Override
    public void start() {
        System.out.println("Clicking pen to extend tip.");
    }

    @Override
    public void close() {
        System.out.println("Clicking pen to retract tip.");
    }
}
