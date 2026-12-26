package ch08;

/**
 * Task 2: Functional Interfaces & the SAM Rule
 *
 * Practice identifying and writing functional interfaces:
 * - @FunctionalInterface annotation (optional, compiler-checked)
 * - default, static, private, private static methods do NOT count toward SAM
 * - public Object method signatures (toString, equals(Object), hashCode) do NOT count toward SAM
 */
public class Task2_FunctionalInterfacesAndSAM {

    @FunctionalInterface
    public interface Sprint {
        void sprint(int speed);
    }

    // Valid functional interface: inherits exactly 1 abstract method (sprint)
    public interface Dash extends Sprint { }

    // Valid functional interface: only reach() is abstract
    @FunctionalInterface
    public interface Climb {
        void reach();
        default void fall() { System.out.println("Careful!"); }
        static int getBackUp() { return 100; }
        private static boolean checkHeight() { return true; }
    }

    // Valid functional interface: Object methods do NOT count toward SAM
    @FunctionalInterface
    public interface Dive {
        String toString();
        boolean equals(Object o);
        int hashCode();
        void dive();
    }

    public static void main(String[] args) {
        // TODO 1: Implement Sprint with a lambda that prints "Sprinting at speed: " + speed, and call sprint(25).

        // TODO 2: Implement Dash with a lambda and call sprint(40) to prove inherited SAM interfaces work with lambdas.

        // TODO 3: Implement Climb with a lambda, call reach(), call fall(), and print Climb.getBackUp().

        // TODO 4: Implement Dive with a lambda and call dive().

        // TODO 5: Try mentally (or in comments) why `interface Bad { boolean equals(Bad b); void act(); }`
        //         is NOT a functional interface, and write a 1-line comment explaining why.
    }
}
