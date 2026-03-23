package strategy.startclose;

public class CapStrategy implements StartCloseStrategy {
    @Override
    public void start() {
        System.out.println("Removing cap from pen.");
    }

    @Override
    public void close() {
        System.out.println("Putting cap back on pen.");
    }
}
