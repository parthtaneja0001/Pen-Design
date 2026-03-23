package factory;

import enums.PenType;
import enums.StartCloseType;
import model.Pen;
import strategy.writing.*;
import strategy.refill.*;
import strategy.startclose.*;

public class PenFactory {

    public static Pen createPen(PenType penType, String inkColor, StartCloseType startCloseType) {
        WritingStrategy writingStrategy = getWritingStrategy(penType);
        RefillStrategy refillStrategy = getRefillStrategy(penType);
        StartCloseStrategy startCloseStrategy = getStartCloseStrategy(startCloseType);

        return new Pen(penType, inkColor, writingStrategy, refillStrategy, startCloseStrategy);
    }

    private static WritingStrategy getWritingStrategy(PenType penType) {
        return switch (penType) {
            case BALLPOINT -> new BallpointWritingStrategy();
            case GEL -> new GelWritingStrategy();
            case INK -> new InkWritingStrategy();
        };
    }

    private static RefillStrategy getRefillStrategy(PenType penType) {
        return switch (penType) {
            case BALLPOINT, GEL -> new StandardRefillStrategy();
            case INK -> new InkRefillStrategy();
        };
    }

    private static StartCloseStrategy getStartCloseStrategy(StartCloseType type) {
        return switch (type) {
            case CAP -> new CapStrategy();
            case CLICK -> new ClickStrategy();
        };
    }
}
