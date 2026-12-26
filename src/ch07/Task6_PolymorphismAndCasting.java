package ch07;

/**
 * Task 6: Polymorphism, Casting, instanceof & Overriding vs Hiding
 *
 * Practice syntax for:
 * - upcasting to superclass / interface (implicit)
 * - downcasting back to subtype (explicit)
 * - safe instanceof pattern matching (avoids ClassCastException)
 * - dynamic dispatch (overridden method) vs reference type (hidden static method / field)
 */
interface HasTail {
    boolean isTailStriped();
}

class Primate {
    protected int age = 2;

    public boolean hasHair() {
        return true;
    }

    public static boolean isBiped() {
        return false;
    }
}

class Lemur extends Primate implements HasTail {
    protected int age = 10; // hides Primate.age

    @Override
    public boolean isTailStriped() {
        return true;
    }

    public static boolean isBiped() { // hides Primate.isBiped()
        return true;
    }
}

public class Task6_PolymorphismAndCasting {
    public static void main(String[] args) {
        Lemur lemur = new Lemur();
        Primate primate = lemur;   // implicit upcast
        HasTail hasTail = lemur;   // implicit upcast

        // TODO 1: Print hasTail.isTailStriped() and primate.hasHair().

        // TODO 2: Print lemur.age vs primate.age AND Lemur.isBiped() vs Primate.isBiped()
        //         to observe hidden members follow the REFERENCE type.

        // TODO 3: Safely downcast primate using `if (primate instanceof Lemur l)` and print l.age.

        // TODO 4: Create Primate plainPrimate = new Primate();
        //         Use `if (plainPrimate instanceof Lemur l)` to prove it safely skips instead of throwing ClassCastException.

        // TODO 5: Add a method printTailInfo(Object obj) that uses `instanceof HasTail t` to print t.isTailStriped().
        //         Call it with lemur and with "not a lemur".

        // TODO 6: In a comment, summarize: what does the OBJECT type decide vs the REFERENCE type?
    }
}
