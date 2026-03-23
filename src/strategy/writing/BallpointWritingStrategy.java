package strategy.writing;

public class BallpointWritingStrategy implements WritingStrategy {
    @Override
    public void write(String text) {
        System.out.println("[Ballpoint] Writing with rolling ball mechanism: " + text);
    }
}
