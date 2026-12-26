package ch04;

import java.util.Arrays;

/**
 * Task 4: Arrays Practice
 *
 * Practice syntax for:
 * - 1D array declaration/initialization and .length field
 * - Arrays.toString(), Arrays.sort(), Arrays.binarySearch()
 * - Arrays.equals(), Arrays.compare(), Arrays.mismatch()
 * - jagged 2D arrays & enhanced for-loop
 * - varargs method parameter
 */
public class Task4_ArraysPractice {
    public static void main(String[] args) {
        // TODO 1: Create int[] nums = {6, 9, 1, 4};
        //         Sort it, then print it using Arrays.toString(nums).

        // TODO 2: Using the sorted nums array, print Arrays.binarySearch() for:
        //         4 (found) and 5 (not found -> -(insertionIndex) - 1).

        // TODO 3: Create String[] words = {"10", "9", "100", "a", "A"};
        //         Sort and print it (remember the 7Up order: numbers -> Uppercase -> lowercase).

        // TODO 4: Compare {1, 2} and {1, 3} using:
        //         ==, Arrays.equals(), Arrays.compare(), and Arrays.mismatch().

        // TODO 5: Create a jagged 2D array {{1, 4}, {3}, {9, 8, 7}}
        //         and print each row using nested enhanced for-loops.

        // TODO 6: Call printCount("cat", "dog", "bird") below using varargs.
    }

    static void printCount(String... items) {
        // TODO: Print items.length and Arrays.toString(items)
    }
}
