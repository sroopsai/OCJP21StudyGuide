package ch10;

import java.util.IntSummaryStatistics;
import java.util.OptionalDouble;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * Task 5: Primitive Streams, Primitive Optionals & Summary Statistics
 *
 * Practice syntax for:
 * - IntStream, LongStream, DoubleStream
 * - range() (exclusive end) vs rangeClosed() (inclusive end)
 * - mapToInt(), mapToDouble(), mapToLong(), mapToObj(), boxed()
 * - OptionalInt, OptionalLong, OptionalDouble (getAsInt/Long/Double)
 * - summaryStatistics() to compute min, max, sum, avg, count in ONE pass
 */
public class Task5_PrimitiveStreamsAndStats {

    private static int range(IntStream ints) {
        IntSummaryStatistics stats = ints.summaryStatistics();
        if (stats.getCount() == 0) throw new RuntimeException("Empty stream!");
        return stats.getMax() - stats.getMin();
    }

    public static void main(String[] args) {
        // 1. range vs rangeClosed
        System.out.print("range(1, 6):       ");
        IntStream.range(1, 6).forEach(System.out::print);
        System.out.println();

        System.out.print("rangeClosed(1, 5): ");
        IntStream.rangeClosed(1, 5).forEach(System.out::print);
        System.out.println();

        // 2. sum() & average()
        long sum = LongStream.of(5, 10).sum();
        System.out.println("LongStream sum: " + sum);

        OptionalDouble avg = IntStream.rangeClosed(1, 10).average();
        avg.ifPresent(a -> System.out.println("avg(1..10): " + a));
        System.out.println("getAsDouble: " + avg.getAsDouble());

        // 3. Mapping between Stream<T> and primitive streams
        int totalLen = Stream.of("penguin", "fish").mapToInt(String::length).sum();
        System.out.println("totalLen: " + totalLen);

        Stream<Integer> boxed = IntStream.of(1, 2, 3).boxed();
        System.out.println("boxed count: " + boxed.count());

        // 4. DoubleStream infinite + limit
        System.out.print("fractions: ");
        DoubleStream.iterate(0.5, d -> d / 2).limit(3).forEach(d -> System.out.print(d + " "));
        System.out.println();

        // 5. summaryStatistics()
        System.out.println("range(2, 10, 4, 7): " + range(IntStream.of(2, 10, 4, 7)));

        // TODO 1: Create an IntStream of 1..100 and print its count, min, max, sum, and average via summaryStatistics().
        // TODO 2: Map Stream.of("1", "2", "3") to an IntStream using mapToInt(Integer::parseInt) and print the sum.
    }
}
