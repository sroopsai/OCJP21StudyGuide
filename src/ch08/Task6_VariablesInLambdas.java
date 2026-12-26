package ch08;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Task 6: Working with Variables in Lambdas
 *
 * Practice rules for:
 * - Parameter type inference with var (all params must use same style!)
 * - Optional modifiers on typed/var parameters (final var, @Deprecated var)
 * - Local variables inside lambda blocks (cannot redeclare outer local/param names)
 * - Referencing instance, static, and final / effectively final local variables
 */
public class Task6_VariablesInLambdas {
    private String color = "black";
    private static String species = "Crow";

    public void caw(String name) {
        String volume = "loudly"; // effectively final (never reassigned)

        Consumer<String> consumer = s ->
                System.out.println(species + " " + name + " says " + volume
                        + " (" + s + ") and is " + color);

        // Instance & static fields may still be mutated!
        color = "midnight black";
        species = "Raven";

        consumer.accept("caw!");

        // TODO 1: Uncommenting `volume = "softly";` breaks compilation on the lambda line.
        //         Why? Write a short comment explaining "effectively final".
    }

    public static void main(String[] args) {
        new Task6_VariablesInLambdas().caw("Caty");

        // var in lambda parameters (consistent across all params)
        var nums = new ArrayList<>(List.of(5, 1, 4, 2, 3));
        nums.sort((final var x, var y) -> x.compareTo(y));
        System.out.println("Sorted: " + nums);

        // Local variable declared inside a lambda block
        Predicate<Integer> positive = x -> {
            int threshold = 0; // OK: fresh name not used outside
            return x > threshold;
        };
        System.out.println("positive(3): " + positive.test(3));

        // TODO 2: Add a method consume(Consumer<Integer> c, int num) and call it with `(var x) -> ...`.
        // TODO 3: Write a comment listing the 3 valid parameter list styles and why `(var x, y) -> ...` fails.
    }
}
