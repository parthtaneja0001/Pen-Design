package strategy.refill;

public class StandardRefillStrategy implements RefillStrategy {
    @Override
    public void refill(String color) {
        System.out.println("Refilled with " + color + " cartridge");
    }
}
