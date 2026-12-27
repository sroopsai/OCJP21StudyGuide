package ch10;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Task 6: Predefined Collectors, groupingBy, partitioningBy, teeing & Spliterator
 *
 * Practice syntax for:
 * - Collectors.joining(), averagingInt(), toCollection(), toList() vs Stream.toList()
 * - Collectors.toMap() (with merge function & TreeMap::new supplier)
 * - Collectors.groupingBy() (1-, 2-, and 3-arg forms + mapping())
 * - Collectors.partitioningBy() (always has true & false keys!)
 * - Collectors.teeing() (combine two collectors in one pass)
 * - Spliterator: trySplit(), tryAdvance(), forEachRemaining()
 */
public class Task6_CollectorsAndSpliterator {

    record Separations(String spaceSeparated, String commaSeparated) { }

    public static void main(String[] args) {
        // 1. joining & averagingInt
        String joined = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.joining(", "));
        System.out.println("joined: " + joined);

        Double avgLen = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.averagingInt(String::length));
        System.out.println("avgLen: " + avgLen);

        // 2. Collectors.toList() (mutable) vs Stream.toList() (immutable)
        List<String> mutable = Stream.of("a", "b").collect(Collectors.toList());
        mutable.add("c");
        List<String> immutable = Stream.of("a", "b").toList();
        System.out.println("mutable: " + mutable + ", immutable: " + immutable);

        // 3. toMap with duplicate-key merge function & TreeMap supplier
        TreeMap<Integer, String> byLenMap = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.toMap(
                        String::length,
                        k -> k,
                        (s1, s2) -> s1 + "," + s2,
                        TreeMap::new));
        System.out.println("toMap: " + byLenMap);

        // 4. groupingBy & downstream collectors
        Map<Integer, Set<String>> grouped = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.groupingBy(String::length, Collectors.toSet()));
        System.out.println("groupingBy(toSet): " + grouped);

        Map<Integer, Long> counts = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("groupingBy(counting): " + counts);

        // 5. partitioningBy (always contains BOTH true and false keys!)
        Map<Boolean, List<String>> partitioned = Stream.of("lions", "tigers", "bears")
                .collect(Collectors.partitioningBy(s -> s.length() <= 7));
        System.out.println("partitioningBy: " + partitioned);

        // 6. teeing() — two collectors in one pass
        Separations sep = List.of("x", "y", "z").stream()
                .collect(Collectors.teeing(
                        Collectors.joining(" "),
                        Collectors.joining(","),
                        Separations::new));
        System.out.println("teeing: " + sep);

        // 7. Spliterator
        var bag = List.of("bird-", "bunny-", "cat-", "dog-", "fish-", "lamb-", "mouse-");
        Spliterator<String> original = bag.spliterator();
        Spliterator<String> emma = original.trySplit();
        System.out.print("emma: ");
        emma.forEachRemaining(System.out::print);
        System.out.println();

        System.out.print("rest (first one via tryAdvance): ");
        original.tryAdvance(System.out::print);
        System.out.print(" | remaining: ");
        original.forEachRemaining(System.out::print);
        System.out.println();

        // TODO 1: Collect Stream.of("lions", "tigers", "bears").filter(s -> s.startsWith("t"))
        //         into a TreeSet<String> using Collectors.toCollection(TreeSet::new).
        // TODO 2: Use groupingBy + mapping + minBy to find the alphabetically first starting char per length.
    }
}
