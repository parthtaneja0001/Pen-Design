package strategy.writing;

public class InkWritingStrategy implements WritingStrategy {
    @Override
    public void write(String text) {
        System.out.println("[Ink] Writing with fountain nib ink flow: " + text);
    }
}
