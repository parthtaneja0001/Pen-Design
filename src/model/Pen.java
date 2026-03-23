package model;

import enums.PenType;
import exception.OutOfInkException;
import exception.PenNotStartedException;
import strategy.writing.WritingStrategy;
import strategy.refill.RefillStrategy;
import strategy.startclose.StartCloseStrategy;

public class Pen {
    private static final int MAX_INK_LEVEL = 100;

    private final PenType type;
    private String inkColor;
    private boolean isStarted;
    private int inkLevel;

    private final WritingStrategy writingStrategy;
    private final RefillStrategy refillStrategy;
    private final StartCloseStrategy startCloseStrategy;

    public Pen(PenType type, String inkColor,
               WritingStrategy writingStrategy,
               RefillStrategy refillStrategy,
               StartCloseStrategy startCloseStrategy) {
        this.type = type;
        this.inkColor = inkColor;
        this.isStarted = false;
        this.inkLevel = MAX_INK_LEVEL;
        this.writingStrategy = writingStrategy;
        this.refillStrategy = refillStrategy;
        this.startCloseStrategy = startCloseStrategy;
    }

    public void write(String text) {
        if (!isStarted) {
            throw new PenNotStartedException();
        }
        if (inkLevel <= 0) {
            throw new OutOfInkException();
        }
        writingStrategy.write(text);
        inkLevel -= text.length();
        if (inkLevel < 0) inkLevel = 0;
    }

    public void refill(String color) {
        refillStrategy.refill(color);
        this.inkColor = color;
        this.inkLevel = MAX_INK_LEVEL;
    }

    public void start() {
        if (!isStarted) {
            startCloseStrategy.start();
            isStarted = true;
        }
    }

    public void close() {
        if (isStarted) {
            startCloseStrategy.close();
            isStarted = false;
        }
    }

    public PenType getType() {
        return type;
    }

    public String getInkColor() {
        return inkColor;
    }

    public boolean isStarted() {
        return isStarted;
    }

    public int getInkLevel() {
        return inkLevel;
    }
}
