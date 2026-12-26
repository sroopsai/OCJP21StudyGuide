package ch08;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleToIntFunction;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/**
 * Task 5: Convenience Methods & Primitive Functional Interfaces
 *
 * Practice syntax for:
 * - Predicate: and(), or(), negate()
 * - Consumer:  andThen()
 * - Function:  compose() vs andThen()
 * - Primitives: BooleanSupplier, IntPredicate, IntBinaryOperator,
 *               ToIntFunction, DoubleToIntFunction, ObjIntConsumer
 */
public class Task5_ConvenienceAndPrimitives {
    public static void main(String[] args) {
        // 1. Predicate convenience methods
        Predicate<String> egg = s -> s.contains("egg");
        Predicate<String> brown = s -> s.contains("brown");

        // TODO 1: Build brownEggs = egg.and(brown) and otherEggs = egg.and(brown.negate()).
        //         Test both with "brown egg", "white egg", and "stone".
        Predicate<String> brownEggs = egg.and(brown);
        Predicate<String> otherEggs = egg.and(brown.negate());
        System.out.println("brownEggs('brown egg'): " + brownEggs.test("brown egg"));
        System.out.println("otherEggs('white egg'): " + otherEggs.test("white egg"));

        // 2. Consumer.andThen
        Consumer<String> c1 = x -> System.out.print("1: " + x);
        Consumer<String> c2 = x -> System.out.println(", 2: " + x);
        // TODO 2: Combine c1.andThen(c2) and call accept("Annie").
        c1.andThen(c2).accept("Annie");

        // 3. Function.compose vs Function.andThen
        Function<Integer, Integer> plus1 = x -> x + 1;
        Function<Integer, Integer> times2 = x -> x * 2;
        // TODO 3: Compare times2.compose(plus1).apply(3) (8) vs times2.andThen(plus1).apply(3) (7).
        System.out.println("compose: " + times2.compose(plus1).apply(3));
        System.out.println("andThen: " + times2.andThen(plus1).apply(3));

        // 4. Primitive functional interfaces (no autoboxing!)
        BooleanSupplier coinFlip = () -> Math.random() > 0.5;
        IntPredicate isEven = n -> n % 2 == 0;
        IntBinaryOperator add = (a, b) -> a + b;
        ToIntFunction<String> strLen = String::length;
        DoubleToIntFunction truncate = d -> (int) d;
        ObjIntConsumer<String> repeatPrint = (label, count) ->
                System.out.println(label + " x " + count);

        // TODO 4: Call each primitive functional interface method and print the results.
        System.out.println("coinFlip: " + coinFlip.getAsBoolean());
        System.out.println("isEven(4): " + isEven.test(4));
        System.out.println("add(3, 7): " + add.applyAsInt(3, 7));
        System.out.println("strLen: " + strLen.applyAsInt("lambda"));
        System.out.println("truncate(3.9): " + truncate.applyAsInt(3.9));
        repeatPrint.accept("Java", 21);

        // TODO 5: Add a LongSupplier and an IntUnaryOperator (e.g., x -> x * x) and print their outputs.
    }
}
