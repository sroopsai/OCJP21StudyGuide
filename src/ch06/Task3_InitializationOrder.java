package ch06;

/**
 * Task 3: Order of Initialization
 *
 * Practice syntax for:
 * - static initializers (parent -> child, run once)
 * - instance initializers (parent -> child, run per new object)
 * - constructor chaining with this(...) and super(...)
 */
class GiraffeFamily {
    static { System.out.print("A"); }
    { System.out.print("B"); }

    public GiraffeFamily(String name) {
        this(1);
        System.out.print("C");
    }

    public GiraffeFamily() {
        System.out.print("D");
    }

    public GiraffeFamily(int stripes) {
        System.out.print("E");
    }
}

public class Task3_InitializationOrder extends GiraffeFamily {
    static { System.out.print("F"); }

    public Task3_InitializationOrder(int stripes) {
        super("sugar");
        System.out.print("G");
    }

    { System.out.print("H"); }

    public static void main(String[] args) {
        // TODO 1: BEFORE running, write your predicted output in a comment below!
        // Prediction:

        new Task3_InitializationOrder(1);
        System.out.println();
        new Task3_InitializationOrder(2);

        // TODO 2: Explain why "A" and "F" print only once even though we call `new` twice.
        // TODO 3: Explain why "D" never prints.
        // TODO 4: Explain why "E" prints before "C".
        // TODO 5: Add a second instance initializer in Task3_InitializationOrder printing "I" and check where it runs.
        // TODO 6: Check what happens if you add a final int tag; assigned inside an instance initializer block.
    }
}
