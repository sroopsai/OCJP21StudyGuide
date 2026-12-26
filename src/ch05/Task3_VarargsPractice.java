package ch05;

import java.util.Arrays;

/**
 * Task 3: Varargs Practice
 *
 * Practice syntax for:
 * - declaring varargs as the last (and only) parameter
 * - calling with 0 arguments, multiple arguments, and an explicit array
 * - combining a regular parameter with varargs
 * - accessing varargs using length and index
 */
public class Task3_VarargsPractice {
    public static void main(String[] args) {
        // TODO 1: Call walkDog(1), walkDog(1, 2), walkDog(1, 2, 3),
        //         and walkDog(1, new int[]{4, 5}).

        // TODO 2: Write a static int sum(int... nums) method that sums all elements
        //         and test it with sum(), sum(5), and sum(2, 4, 6, 8).

        // TODO 3: Write a static void printFirstAndLast(String label, String... items)
        //         that handles empty items safely, otherwise prints label, items[0], and items[items.length - 1].

        // TODO 4: Test printFirstAndLast with 0 items, 1 item, and 3 items.

        // TODO 5: In a comment, explain why walkDog(1, null) compiles but throws NullPointerException.

        // TODO 6: In a comment, explain why void bad(int... a, int b) does NOT compile.
    }

    static void walkDog(int start, int... steps) {
        System.out.println("start=" + start + ", stepsCount=" + steps.length + ", steps=" + Arrays.toString(steps));
    }
}
