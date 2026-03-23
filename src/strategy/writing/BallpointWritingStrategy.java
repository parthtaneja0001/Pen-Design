package strategy.writing;

public class BallpointWritingStrategy implements WritingStrategy {
    @Override
    public void write(String text) {
        System.out.println("Ballpoint pen writing: " + text);
    }
}
