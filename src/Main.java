import enums.PenType;
import enums.StartCloseType;
import exception.PenNotStartedException;
import factory.PenFactory;
import model.Pen;

public class Main {
    public static void main(String[] args) {

        Pen ballpoint = PenFactory.createPen(PenType.BALLPOINT, "Blue", StartCloseType.CLICK);
        ballpoint.start();
        ballpoint.write("Hello World");
        ballpoint.refill("Red");
        ballpoint.write("Now in red");
        ballpoint.close();

        System.out.println();

        Pen gel = PenFactory.createPen(PenType.GEL, "Black", StartCloseType.CAP);
        gel.start();
        gel.write("Testing gel pen");
        gel.close();

        System.out.println();

        Pen ink = PenFactory.createPen(PenType.INK, "Black", StartCloseType.CAP);
        ink.start();
        ink.write("Fountain pen test");
        ink.refill("Green");
        ink.close();

        System.out.println();

        // writing without starting should throw
        Pen unstarted = PenFactory.createPen(PenType.GEL, "Red", StartCloseType.CLICK);
        try {
            unstarted.write("test");
        } catch (PenNotStartedException e) {
            System.out.println(e.getMessage());
        }
    }
}
