# Pen Design - Low Level Design

A clean OOP solution for designing a Pen system using **Strategy Pattern** and **Factory Pattern**, following SOLID principles.

## How to Run

```bash
# Compile
javac -d out src/enums/*.java src/exception/*.java src/strategy/writing/*.java src/strategy/refill/*.java src/strategy/startclose/*.java src/model/*.java src/factory/*.java src/Main.java

# Run
java -cp out Main
```

## Project Structure

```
src/
├── enums/
│   ├── PenType.java                  # BALLPOINT, GEL, INK
│   └── StartCloseType.java           # CAP, CLICK
├── exception/
│   ├── PenNotStartedException.java   # Thrown if write() called before start()
│   └── OutOfInkException.java        # Thrown if ink runs out
├── strategy/
│   ├── writing/
│   │   ├── WritingStrategy.java              # Interface
│   │   ├── BallpointWritingStrategy.java
│   │   ├── GelWritingStrategy.java
│   │   └── InkWritingStrategy.java
│   ├── refill/
│   │   ├── RefillStrategy.java               # Interface
│   │   ├── StandardRefillStrategy.java       # Shared by ballpoint & gel
│   │   └── InkRefillStrategy.java
│   └── startclose/
│       ├── StartCloseStrategy.java           # Interface
│       ├── CapStrategy.java
│       └── ClickStrategy.java
├── model/
│   └── Pen.java                      # Core class, composes strategies
├── factory/
│   └── PenFactory.java               # Creates pens with correct strategies
└── Main.java                         # Demo
```

## Design Patterns Used

- **Strategy Pattern** — `write()`, `refill()`, and `start()/close()` behaviors are encapsulated in interchangeable strategy interfaces. This avoids class explosion (no need for `BallpointCapPen`, `BallpointClickPen`, etc.).
- **Factory Pattern** — `PenFactory` maps simple inputs (pen type, color, mechanism) to the correct strategy combination, hiding construction complexity from the client.

## SOLID Principles

| Principle | How |
|---|---|
| **Single Responsibility** | `Pen` manages state; each strategy handles one behavior |
| **Open/Closed** | Add new pen types by adding strategy classes — no modification to `Pen` |
| **Liskov Substitution** | All strategy implementations are interchangeable via their interfaces |
| **Interface Segregation** | Three small focused interfaces instead of one large one |
| **Dependency Inversion** | `Pen` depends on abstractions (interfaces), not concrete classes |

## Usage Example

```java
Pen pen = PenFactory.createPen(PenType.BALLPOINT, "Blue", StartCloseType.CLICK);
pen.start();          // Clicking pen to extend tip.
pen.write("Hello");   // [Ballpoint] Writing with rolling ball mechanism: Hello
pen.refill("Red");    // Replacing cartridge with Red ink refill.
pen.close();          // Clicking pen to retract tip.
```

## Adding a New Pen Type

1. Add a value to `PenType` enum
2. Create a new `WritingStrategy` implementation
3. Pick an existing (or create new) `RefillStrategy`
4. Add the mapping in `PenFactory`

No existing classes need to be modified.
