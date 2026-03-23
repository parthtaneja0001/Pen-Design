package strategy.refill;

public class InkRefillStrategy implements RefillStrategy {
    @Override
    public void refill(String color) {
        System.out.println("Filling ink reservoir with " + color + " ink using dropper.");
    }
}
