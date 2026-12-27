package ch10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * Task 4: Intermediate Operations, Pipelines & Lazy Evaluation
 *
 * Practice syntax for:
 * - filter(), distinct(), skip(), limit(), map(), flatMap(), sorted(), peek()
 * - Stream.concat()
 * - Putting together a complete declarative pipeline
 * - Lazy evaluation linking a stream to its backing collection
 */
public class Task4_IntermediateOpsAndPipeline {
    public static void main(String[] args) {
        // 1. Classic pipeline: first 2 names of length 4, alphabetically
        var friends = List.of("Toby", "Anna", "Leroy", "Alex");
        System.out.println("Top 2 (len 4):");
        friends.stream()
                .filter(n -> n.length() == 4)
                .sorted()
                .limit(2)
                .forEach(System.out::println);

        // 2. distinct(), skip(), limit() on infinite stream
        System.out.print("skip(5).limit(2): ");
        Stream.iterate(1, n -> n + 1).skip(5).limit(2).forEach(System.out::print);
        System.out.println();

        System.out.print("distinct: ");
        Stream.of("duck", "duck", "duck", "goose").distinct().forEach(System.out::print);
        System.out.println();

        // 3. map() and flatMap()
        System.out.print("lengths: ");
        Stream.of("monkey", "gorilla", "bonobo").map(String::length).forEach(System.out::print);
        System.out.println();

        List<String> zero = List.of();
        var one = List.of("Bonobo");
        var two = List.of("Mama Gorilla", "Baby Gorilla");
        Stream.of(zero, one, two)
                .flatMap(List::stream)
                .forEach(s -> System.out.println("flatMap: " + s));

        // 4. Stream.concat() & sorted(Comparator)
        Stream.concat(Stream.of("brown bear-"), Stream.of("grizzly-"))
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::print);
        System.out.println();

        // 5. Lazy evaluation linked to underlying list
        var cats = new ArrayList<String>();
        cats.add("Annie");
        cats.add("Ripley");
        var catStream = cats.stream();
        cats.add("KC"); // added BEFORE terminal op runs!
        System.out.println("catStream count: " + catStream.count()); // 3

        // TODO 1: Add peek() to debug which strings pass a filter before count().
        // TODO 2: In a comment, explain why `Stream.generate(() -> "Elsa").sorted().limit(2)` hangs,
        //         while putting limit(2) BEFORE sorted() prints "Elsa" twice.
    }
}
