package strategy.startclose;

public class CapStrategy implements StartCloseStrategy {
    @Override
    public void start() {
        System.out.println("Cap removed");
    }

    @Override
    public void close() {
        System.out.println("Cap closed");
    }
}
