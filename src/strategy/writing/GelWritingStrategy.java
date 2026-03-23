package strategy.writing;

public class GelWritingStrategy implements WritingStrategy {
    @Override
    public void write(String text) {
        System.out.println("Gel pen writing: " + text);
    }
}
