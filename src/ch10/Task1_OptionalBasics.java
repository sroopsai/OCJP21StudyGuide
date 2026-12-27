package ch10;

import java.util.Optional;

/**
 * Task 1: Optional — Creation, Safe Unwrapping & Chaining
 *
 * Practice syntax for:
 * - Optional.empty(), Optional.of(), Optional.ofNullable()
 * - isPresent(), get(), ifPresent(), orElse(), orElseGet(), orElseThrow()
 * - Chaining map(), filter(), and flatMap() on Optional
 */
public class Task1_OptionalBasics {

    public static Optional<Double> average(int... scores) {
        if (scores.length == 0) return Optional.empty();
        int sum = 0;
        for (int score : scores) sum += score;
        return Optional.of((double) sum / scores.length);
    }

    public static void threeDigit(Optional<Integer> optional) {
        optional.map(n -> "" + n)
                .filter(s -> s.length() == 3)
                .ifPresent(System.out::println);
    }

    public static Optional<Integer> parseLength(String text) {
        return text == null ? Optional.empty() : Optional.of(text.length());
    }

    public static void main(String[] args) {
        Optional<Double> avg = average(90, 100);
        Optional<Double> empty = average();

        System.out.println("avg: " + avg);     // Optional[95.0]
        System.out.println("empty: " + empty); // Optional.empty

        avg.ifPresent(v -> System.out.println("Present value: " + v));

        System.out.println("orElse: " + empty.orElse(Double.NaN));
        System.out.println("orElseGet: " + empty.orElseGet(() -> 0.0));

        // Optional.ofNullable handles null safely
        String maybeNull = null;
        Optional<String> safe = Optional.ofNullable(maybeNull);
        System.out.println("ofNullable(null).isPresent(): " + safe.isPresent());

        // Chaining map + filter + ifPresent
        threeDigit(Optional.of(4));   // prints nothing
        threeDigit(Optional.of(123)); // prints 123

        // flatMap avoids Optional<Optional<Integer>>
        Optional<String> word = Optional.of("streams");
        Optional<Integer> len = word.flatMap(Task1_OptionalBasics::parseLength);
        System.out.println("flatMap length: " + len);

        // TODO 1: Call empty.orElseThrow(() -> new IllegalStateException("No scores")) inside a try/catch
        //         and print the caught exception message.
        // TODO 2: In a comment, explain why `empty.orElseGet(() -> new IllegalStateException())` fails to compile.
    }
}
