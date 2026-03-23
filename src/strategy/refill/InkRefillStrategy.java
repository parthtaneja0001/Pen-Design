package strategy.refill;

public class InkRefillStrategy implements RefillStrategy {
    @Override
    public void refill(String color) {
        System.out.println("Refilled reservoir with " + color + " ink");
    }
}
