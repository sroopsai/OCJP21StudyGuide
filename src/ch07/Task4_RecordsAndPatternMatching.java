package ch07;

import java.util.List;

/**
 * Task 4: Records & Java 21 Record Pattern Matching
 *
 * Practice syntax for:
 * - record declaration (immutable, implicitly final)
 * - compact constructor (validation + parameter transformation, NO parentheses!)
 * - overloaded constructor calling this(...)
 * - auto-generated accessors, equals(), hashCode(), toString()
 * - Java 21 nested record pattern matching in instanceof & switch
 */
record Crane(int numberEggs, String name) {
    // TODO 1: Add a compact constructor that:
    //         - throws IllegalArgumentException if numberEggs < 0 or name is null/blank
    //         - normalizes name so only the first letter is uppercase (e.g., "cRAIG" -> "Craig")

    // TODO 2: Add an overloaded constructor Crane(String first, String last)
    //         that delegates via this(0, first + " " + last).
}

record Bear(String name, List<String> favoriteThings) {}
record Couple(Bear a, Bear b) {}
record SnakeBox(Object data) {}

public class Task4_RecordsAndPatternMatching {
    public static void main(String[] args) {
        // TODO 3: Create two Crane(2, "cRAIG") instances and print:
        //         toString(), numberEggs(), name(), equals(), and compare hashCode().

        // TODO 4: Create Couple c = new Couple(new Bear("Yogi", List.of("Picnic")), new Bear("Fozzie", List.of("Jokes")));
        //         Use nested record pattern matching with instanceof to extract BOTH names and print them.

        // TODO 5: Write showData(SnakeBox box) using switch record pattern matching:
        //         Long -> hiss + 1, Integer -> n + 10, Number -> num.intValue() + 100, Object -> -1.
        //         Test with 1, 2L, 3.0, and "text".

        // TODO 6: In a comment, explain why a record cannot declare extra instance fields or extend another class.
    }
}
