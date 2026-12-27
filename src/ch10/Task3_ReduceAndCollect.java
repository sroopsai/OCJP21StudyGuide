package ch10;

import java.util.TreeSet;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;

/**
 * Task 3: Reductions — reduce() & 3-Argument collect()
 *
 * Practice syntax for:
 * - reduce(identity, accumulator)
 * - reduce(accumulator) -> returns Optional<T>
 * - reduce(identity, accumulator, combiner) -> mixed types / parallel-ready
 * - collect(supplier, accumulator, combiner) -> mutable reduction
 */
public class Task3_ReduceAndCollect {
    public static void main(String[] args) {
        // 1. reduce with identity
        String word = Stream.of("w", "o", "l", "f").reduce("", String::concat);
        System.out.println("word: " + word);

        int product = Stream.of(3, 5, 6).reduce(1, (a, b) -> a * b);
        System.out.println("product: " + product); // 90

        // 2. reduce without identity (returns Optional)
        BinaryOperator<Integer> mul = (a, b) -> a * b;
        System.out.println("empty: " + Stream.<Integer>empty().reduce(mul));
        System.out.println("one:   " + Stream.of(3).reduce(mul));
        System.out.println("three: " + Stream.of(3, 5, 6).reduce(mul));

        // 3. 3-arg reduce (String -> total character count)
        int totalChars = Stream.of("w", "o", "l", "f!")
                .reduce(0, (i, s) -> i + s.length(), (a, b) -> a + b);
        System.out.println("totalChars: " + totalChars); // 5

        // 4. 3-arg collect (mutable reduction)
        StringBuilder sb = Stream.of("w", "o", "l", "f")
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append);
        System.out.println("StringBuilder collect: " + sb);

        TreeSet<String> sortedSet = Stream.of("w", "o", "l", "f")
                .collect(TreeSet::new, TreeSet::add, TreeSet::addAll);
        System.out.println("TreeSet collect: " + sortedSet); // [f, l, o, w]

        // TODO 1: Use reduce() with identity 0 to sum Stream.of(10, 20, 30, 40).
        // TODO 2: Use 3-arg collect() to collect Stream.of("a", "b", "c") into an ArrayList<String>.
    }
}
