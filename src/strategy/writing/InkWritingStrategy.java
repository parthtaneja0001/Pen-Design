package strategy.writing;

public class InkWritingStrategy implements WritingStrategy {
    @Override
    public void write(String text) {
        System.out.println("Fountain pen writing: " + text);
    }
}
