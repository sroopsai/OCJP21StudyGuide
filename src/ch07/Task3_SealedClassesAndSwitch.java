package ch07;

/**
 * Task 3: Sealed Classes & Exhaustive Pattern-Matching switch
 *
 * Practice syntax for:
 * - abstract sealed class (same-file subclasses -> permits is optional!)
 * - final, sealed, and non-sealed direct subclass modifiers
 * - exhaustive pattern-matching switch with NO default branch
 */
abstract sealed class Fish permits Trout, Bass, Salmon {}

final class Trout extends Fish {}
final class Bass extends Fish {}
non-sealed class Salmon extends Fish {} // Can be extended freely!

// TODO 1: Create class AtlanticSalmon extends Salmon (allowed because Salmon is non-sealed!).

public class Task3_SealedClassesAndSwitch {
    // TODO 2: Write describeFish(Fish fish) using an exhaustive switch expression
    //         handling Trout, Bass, and Salmon (NO default clause needed!).

    public static void main(String[] args) {
        // TODO 3: Call describeFish with new Trout(), new Bass(), new Salmon(), and new AtlanticSalmon().
        // TODO 4: Create a sealed interface Swims permits DuckSwim, SwanSwim (with final implementing classes)
        //         inside this file or as package-private types.
        // TODO 5: Test polymorphism: Fish f = new AtlanticSalmon(); print describeFish(f).
        // TODO 6: In a comment, list the 3 modifiers allowed on a direct subclass of a sealed class
        //         (and the 2 allowed on a subinterface of a sealed interface).
    }
}
