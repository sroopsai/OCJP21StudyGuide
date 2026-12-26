package ch07;

/**
 * Task 5: Nested Classes (Inner, static Nested, Local, Anonymous)
 *
 * Practice syntax for:
 * - inner class needing an outer instance (outer.new Inner())
 * - accessing shadowed outer field with Outer.this.x
 * - static nested class (no outer instance needed)
 * - local class accessing final / effectively final local variable
 * - anonymous class implementing an interface
 */
public class Task5_NestedClasses {
    private int x = 10;

    // Inner (non-static) class
    class Inner {
        private int x = 20;

        public void printBoth() {
            // TODO 1: Print this.x (20) and Task5_NestedClasses.this.x (10).
        }
    }

    // Static nested class
    static class StaticBox {
        private final int value;

        StaticBox(int value) {
            this.value = value;
        }

        int getValue() {
            return value;
        }
    }

    interface Greeter {
        String greet(String name);
    }

    public void runLocalAndAnonymous() {
        int multiplier = 5; // effectively final!

        // TODO 3: Declare a local class Multiplier inside this method that multiplies n * multiplier.
        //         Instantiate it and print multiply(4).

        // TODO 4: Create an anonymous class implementing Greeter that returns "Hello, " + name + "!".
        //         Call greet("Java 21") and print it. (Remember the semicolon after };!)
    }

    public static void main(String[] args) {
        // TODO 2: Instantiate Inner via outer.new Inner() and call printBoth().
        //         Also instantiate StaticBox WITHOUT an outer instance and print getValue().
        var outer = new Task5_NestedClasses();

        // TODO 5: Call outer.runLocalAndAnonymous().
        // TODO 6: Bonus - declare a nested record Pair(int a, int b) inside this class and create it from main()
        //         (nested records are implicitly static!).
    }
}
