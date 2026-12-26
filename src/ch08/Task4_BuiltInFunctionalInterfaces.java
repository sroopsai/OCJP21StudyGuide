package ch08;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Task 4: The 9 Core Built-in Functional Interfaces (java.util.function)
 *
 * Memorize the exact method names & signatures:
 * - Supplier<T>           : T get()
 * - Consumer<T>           : void accept(T)
 * - BiConsumer<T, U>      : void accept(T, U)
 * - Predicate<T>          : boolean test(T)
 * - BiPredicate<T, U>     : boolean test(T, U)
 * - Function<T, R>        : R apply(T)
 * - BiFunction<T, U, R>   : R apply(T, U)
 * - UnaryOperator<T>      : T apply(T)
 * - BinaryOperator<T>     : T apply(T, T)
 */
public class Task4_BuiltInFunctionalInterfaces {
    public static void main(String[] args) {
        // TODO 1: Supplier<LocalDate> using LocalDate::now and Supplier<ArrayList<String>> using ArrayList::new.
        Supplier<LocalDate> today = () -> LocalDate.now();
        Supplier<ArrayList<String>> listFactory = ArrayList::new;
        System.out.println("Today: " + today.get() + ", empty list: " + listFactory.get());

        // TODO 2: Consumer<String> using System.out::println, call accept("Annie").
        Consumer<String> printer = s -> System.out.println(s);
        printer.accept("Annie");

        // TODO 3: BiConsumer<String, Integer> using map::put, insert ("chicken", 7) and ("chick", 1).
        var map = new HashMap<String, Integer>();
        BiConsumer<String, Integer> putter = (k, v) -> map.put(k, v);
        putter.accept("chicken", 7);
        putter.accept("chick", 1);
        System.out.println("Map: " + map);

        // TODO 4: Predicate<String> (String::isEmpty) and BiPredicate<String, String> (String::startsWith).
        Predicate<String> emptyCheck = String::isEmpty;
        BiPredicate<String, String> prefixCheck = String::startsWith;
        System.out.println("isEmpty(\"\"): " + emptyCheck.test(""));
        System.out.println("startsWith: " + prefixCheck.test("chicken", "chick"));

        // TODO 5: Function<String, Integer> (String::length) and BiFunction<String, String, String> (String::concat).
        Function<String, Integer> len = String::length;
        BiFunction<String, String, String> join = String::concat;
        System.out.println("length: " + len.apply("cluck"));
        System.out.println("concat: " + join.apply("baby ", "chick"));

        // TODO 6: UnaryOperator<String> (String::toUpperCase) and BinaryOperator<String> (String::concat).
        UnaryOperator<String> upper = String::toUpperCase;
        BinaryOperator<String> merge = String::concat;
        System.out.println("upper: " + upper.apply("chirp"));
        System.out.println("merge: " + merge.apply("baby ", "chick"));
    }
}
