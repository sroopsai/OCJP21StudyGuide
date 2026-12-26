package ch05;

/**
 * Task 5: Pass-by-Value, Return Values & Autoboxing/Unboxing
 *
 * Practice syntax for:
 * - pass-by-value with primitives (swap does not change caller)
 * - pass-by-value with references (reassigning String vs mutating StringBuilder)
 * - capturing vs ignoring return values
 * - autoboxing, unboxing, and safely guarding against null before unboxing
 */
public class Task5_PassByValueAndBoxing {
    public static void main(String[] args) {
        // TODO 1: Call swap(a, b) with a = 1, b = 2 and print a and b afterward (still 1 and 2!).
        int a = 1;
        int b = 2;

        // TODO 2: Pass a String "Webby" to reassignString(s) and print s afterward (still "Webby").

        // TODO 3: Pass a StringBuilder("Webby") to appendText(sb) and print sb afterward ("WebbyGeorgette").

        // TODO 4: Call addOne(tickets) once ignoring the return value, then once assigning it back.
        //         Print tickets after each call.
        int tickets = 2;

        // TODO 5: Autobox an int into Integer, unbox it back into an int, and unbox an Integer into a long.

        // TODO 6: Declare Integer maybeNull = null;
        //         Safely convert it to int (defaulting to 0 if null) so you avoid NullPointerException.
    }

    static void swap(int x, int y) {
        int temp = x;
        x = y;
        y = temp;
    }

    static void reassignString(String s) {
        s = "Georgette";
    }

    static void appendText(StringBuilder sb) {
        sb.append("Georgette");
    }

    static int addOne(int n) {
        return n + 1;
    }
}
