package ch08;

import java.util.ArrayList;
import java.util.List;

/**
 * Task 1: Simple Lambdas & Deferred Execution
 *
 * Practice syntax for:
 * - Replacing a single-method helper class with a lambda expression
 * - Short vs verbose lambda forms: a -> expr vs (Animal a) -> { return expr; }
 * - Zero-, one-, and two-parameter lambdas
 */
public class Task1_SimpleLambdas {

    public record Animal(String species, boolean canHop, boolean canSwim) { }

    @FunctionalInterface
    public interface CheckTrait {
        boolean test(Animal a);
    }

    @FunctionalInterface
    public interface ZeroArgMessage {
        String get();
    }

    @FunctionalInterface
    public interface TwoArgCheck {
        boolean compare(String a, String b);
    }

    private static void print(List<Animal> animals, CheckTrait checker) {
        for (Animal animal : animals) {
            if (checker.test(animal)) {
                System.out.print(animal.species() + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        var animals = new ArrayList<Animal>();
        animals.add(new Animal("fish", false, true));
        animals.add(new Animal("kangaroo", true, false));
        animals.add(new Animal("rabbit", true, false));
        animals.add(new Animal("turtle", false, true));

        // TODO 1: Print animals that can hop using the shortest lambda form: a -> a.canHop()
        System.out.print("Can hop: ");
        print(animals, a -> false); // <-- replace lambda

        // TODO 2: Print animals that can swim using the verbose lambda form: (Animal a) -> { return a.canSwim(); }
        System.out.print("Can swim: ");
        print(animals, a -> false); // <-- replace lambda

        // TODO 3: Print animals that cannot swim (a -> !a.canSwim()).
        System.out.print("Cannot swim: ");
        print(animals, a -> false); // <-- replace lambda

        // TODO 4: Create a ZeroArgMessage lambda () -> "Deferred execution works!" and print msg.get().

        // TODO 5: Create a TwoArgCheck lambda (x, y) -> x.startsWith(y) and test it with ("kangaroo", "kan").

        // TODO 6: In a comment, explain why `var bad = (Animal a) -> a.canHop();` does NOT compile.
    }
}
