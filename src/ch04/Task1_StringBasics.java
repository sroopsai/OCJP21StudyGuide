package ch04;

/**
 * Task 1: String Basics & Common Methods
 *
 * Practice syntax for:
 * - concatenation (+ and +=, left-to-right rules)
 * - length(), charAt(), substring(), indexOf()
 * - toUpperCase(), toLowerCase()
 * - equals(), equalsIgnoreCase()
 * - startsWith(), endsWith(), contains(), replace()
 * - strip(), stripLeading(), stripTrailing(), trim(), isEmpty(), isBlank()
 * - formatted() with %s, %d, %.2f, %n
 * - method chaining
 */
public class Task1_StringBasics {
    public static void main(String[] args) {
        // TODO 1: Print (1 + 2 + "c") and ("c" + 1 + 2) and explain the difference in a comment.

        // TODO 2: Given raw = "  \t  Java_21_Core   ", clean it with method chaining:
        //         strip whitespace -> replace '_' with ' ' -> convert to uppercase.
        //         Print both the original (to prove immutability) and the cleaned result.
        String raw = "  \t  Java_21_Core   ";

        // TODO 3: On cleaned string "JAVA 21 CORE":
        //         - print length(), charAt(0), substring(5, 7), and indexOf("CORE")
        //         - check startsWith("JAVA"), endsWith("CORE"), contains("21")

        // TODO 4: Compare "abc" and "ABC" using equals() and equalsIgnoreCase().

        // TODO 5: Compare " ".isEmpty() vs " ".isBlank() and print both.

        // TODO 6: Use formatted() to print:
        //         "User: Kate | Order: 5 | Total: $90.25"
        //         using %s, %d, and %.2f (with %n at the end).
        String user = "Kate";
        int orderId = 5;
        double total = 90.25;
    }
}
