package ch05;

import static java.lang.Math.max;
import static java.util.Arrays.asList;

/**
 * Task 4: Static vs Instance, Initializers & Static Imports
 *
 * Practice syntax for:
 * - shared static fields vs per-object instance fields
 * - static final constants and static { ... } initializer blocks
 * - calling static methods vs instance methods
 * - calling static member through a null reference (no NPE!)
 * - using static imports (max, asList)
 */
public class Task4_StaticVsInstance {
    // TODO 1: Add a private static int instanceCount;
    //         Increment it inside the constructor so every new object bumps the shared count.

    // TODO 2: Add a private static final int SECONDS_PER_HOUR;
    //         Initialize it inside a static { ... } block (e.g., 60 * 60) and print a message
    //         showing the static block ran once when the class loaded.

    private final String label;

    public Task4_StaticVsInstance(String label) {
        this.label = label;
    }

    public void printLabel() {
        System.out.println("Instance label: " + label);
    }

    public static void main(String[] args) {
        // TODO 3: Create 3 instances of Task4_StaticVsInstance, call printLabel() on one,
        //         and print the shared instanceCount.

        // TODO 4: Declare Task4_StaticVsInstance ref = null;
        //         Access a static field or call a static method via ref (observe NO NullPointerException).

        // TODO 5: Use the static imports above (no Math. or Arrays. prefix!) to print
        //         max(10, 25) and asList("one", "two", "three").

        // TODO 6: In a comment, explain why a static method cannot call printLabel() directly without an instance.
    }
}
