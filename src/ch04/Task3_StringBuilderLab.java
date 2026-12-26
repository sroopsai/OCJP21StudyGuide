package ch04;

/**
 * Task 3: StringBuilder Lab
 *
 * Practice syntax for:
 * - StringBuilder constructors: (), (String), (int capacity)
 * - append(), appendCodePoint()
 * - insert(), delete(), deleteCharAt(), replace(), reverse()
 * - substring() (read-only) and toString()
 * - mutability, chaining, and == vs equals()
 */
public class Task3_StringBuilderLab {
    public static void main(String[] args) {
        // TODO 1: Use a StringBuilder and a for-loop to build "abcdefghijklmnopqrstuvwxyz".

        // TODO 2: Start with new StringBuilder("animals"):
        //         insert "-" at index 7, then at index 0, then at index 4. Print result (-ani-mals-).

        // TODO 3: Start with new StringBuilder("pigeon dirty"):
        //         replace(3, 6, "sty") and print result (pigsty dirty).

        // TODO 4: Reverse new StringBuilder("ABC") and print it. Also appendCodePoint(87) ('W') to a builder.

        // TODO 5: Create two separate StringBuilder instances holding "hello".
        //         Print (sb1 == sb2), (sb1.equals(sb2)), and (sb1.toString().equals(sb2.toString())).

        // TODO 6: Show chaining mutates the same object:
        //         var a = new StringBuilder("abc");
        //         var b = a.append("de");
        //         b.append("f");
        //         Print both a and b, and (a == b).
    }
}
