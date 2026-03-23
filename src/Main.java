import enums.PenType;
import enums.StartCloseType;
import exception.PenNotStartedException;
import factory.PenFactory;
import model.Pen;

public class Main {
    public static void main(String[] args) {

        // --- Ballpoint pen with click mechanism ---
        System.out.println("=== Ballpoint Pen (Click) ===");
        Pen ballpoint = PenFactory.createPen(PenType.BALLPOINT, "Blue", StartCloseType.CLICK);
        ballpoint.start();
        ballpoint.write("Hello World");
        ballpoint.refill("Red");
        ballpoint.write("Now in red");
        ballpoint.close();

        // --- Gel pen with cap ---
        System.out.println("\n=== Gel Pen (Cap) ===");
        Pen gel = PenFactory.createPen(PenType.GEL, "Black", StartCloseType.CAP);
        gel.start();
        gel.write("Smooth writing");
        gel.close();

        // --- Ink pen with cap ---
        System.out.println("\n=== Ink Pen (Cap) ===");
        Pen ink = PenFactory.createPen(PenType.INK, "Black", StartCloseType.CAP);
        ink.start();
        ink.write("Fountain pen writing");
        ink.refill("Green");
        ink.close();

        // --- Exception: writing without starting ---
        System.out.println("\n=== Exception Demo ===");
        Pen unstarted = PenFactory.createPen(PenType.GEL, "Red", StartCloseType.CLICK);
        try {
            unstarted.write("This should fail");
        } catch (PenNotStartedException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
