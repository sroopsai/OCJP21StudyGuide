package ch10;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * Task 2: Stream Sources & Common Terminal Operations
 *
 * Practice syntax for:
 * - Finite sources: Stream.empty(), Stream.of(), list.stream(), list.parallelStream()
 * - Infinite sources: Stream.generate(), 2-arg & 3-arg Stream.iterate()
 * - Terminal ops: count(), min(), max(), findAny(), findFirst(),
 *                 anyMatch(), allMatch(), noneMatch(), forEach()
 */
public class Task2_StreamSourcesAndTerminalOps {
    public static void main(String[] args) {
        // 1. Finite sources
        Stream<String> empty = Stream.empty();
        System.out.println("empty count: " + empty.count());

        Stream<String> animals = Stream.of("monkey", "ape", "bonobo");
        Optional<String> shortest = animals.min((s1, s2) -> s1.length() - s2.length());
        shortest.ifPresent(s -> System.out.println("shortest: " + s));

        // 2. Infinite source short-circuited by findAny()
        Stream<String> infinite = Stream.generate(() -> "chimp");
        infinite.findAny().ifPresent(s -> System.out.println("findAny(infinite): " + s));

        // 3. 3-arg iterate (stops when predicate returns false!)
        System.out.print("Odd < 10: ");
        Stream.iterate(1, n -> n < 10, n -> n + 2)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 4. Matching terminal operations
        var list = List.of("monkey", "2", "chimp");
        Predicate<String> startsWithLetter = x -> Character.isLetter(x.charAt(0));
        System.out.println("anyMatch:  " + list.stream().anyMatch(startsWithLetter));  // true
        System.out.println("allMatch:  " + list.stream().allMatch(startsWithLetter));  // false
        System.out.println("noneMatch: " + list.stream().noneMatch(startsWithLetter)); // false

        // TODO 1: Find the longest animal name from List.of("monkey", "gorilla", "bonobo") using max().
        // TODO 2: Create a parallelStream() from `list` and print each element with forEach().
        // TODO 3: In a comment, explain why a Stream cannot be reused after a terminal operation runs.
    }
}
