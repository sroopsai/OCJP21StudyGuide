package ch05;

/**
 * Task 6: Method Overloading & Resolution Order
 *
 * Practice syntax for:
 * - overloading by parameter count, type, and order
 * - exact match -> wider primitive -> autoboxing -> varargs
 * - String vs CharSequence vs Object
 */
public class Task6_MethodOverloading {
    public static void main(String[] args) {
        // TODO 1: Uncomment and trace what each call prints BEFORE running:
        // System.out.println(glide("a"));
        // System.out.println(glide("a", "b"));
        // System.out.println(glide("a", "b", "c"));

        // TODO 2: Write four overloaded methods named describe(...):
        //         - describe(int x)       -> returns "exact int"
        //         - describe(long x)      -> returns "wider long"
        //         - describe(Integer x)   -> returns "autoboxed Integer"
        //         - describe(int... x)    -> returns "varargs int..."

        // TODO 3: Call describe(5) and print the result.

        // TODO 4: Temporarily comment out describe(int) and verify describe(5) picks wider long.

        // TODO 5: Temporarily comment out describe(long) too and verify describe(5) picks autoboxed Integer.

        // TODO 6: Write overloaded show(CharSequence cs) and show(Object o).
        //         Call show("hello"), show(new StringBuilder("hi")), and show(42).
    }

    static String glide(String s) { return "1"; }
    static String glide(String... s) { return "2"; }
    static String glide(Object o) { return "3"; }
    static String glide(String s, String t) { return "4"; }
}
