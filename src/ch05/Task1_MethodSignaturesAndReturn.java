package ch05;

/**
 * Task 1: Method Signatures, Access Modifiers & Return Types
 *
 * Practice syntax for:
 * - public, protected, package-private, and private methods
 * - optional specifiers (final, static) before the return type
 * - void methods with early return;
 * - returning compatible primitive/object values
 * - method signature = name + parameter types & order
 */
public class Task1_MethodSignaturesAndReturn {
    public static void main(String[] args) {
        var demo = new Task1_MethodSignaturesAndReturn();

        // TODO 1: Write a public void method swim(int distance) that returns early if distance <= 0,
        //         otherwise prints "Swimming " + distance + " meters".
        //         Call it with 0 and with 15.

        // TODO 2: Write a package-private method greet(String name, int hour) returning a String
        //         (e.g., "Good morning, Kate" or "Hello, Kate"). Print the result.

        // TODO 3: Write another method with the same name greet(int hour, String name)
        //         to prove parameter TYPE ORDER changes the method signature.

        // TODO 4: Write a private final int add(int a, int b) method and print its result.

        // TODO 5: Write a static method validatePositive(int n) throws IllegalArgumentException
        //         that throws if n < 0. Call it with 5.

        // TODO 6: In a comment, explain why changing only the return type is NOT a valid overload.
    }
    public void swim(int distance) {
        if (distance <= 0) return;
        else {
            System.out.println("Swimming " + distance + " meters");
        }
    }

    String greet(String name, int hour) {
        return "good morning, " + name;
    }

    String greet(int hour, String name) {
        return "good morning, " + name;
    }

    private final int add(int a, int b) {
        return a + b;
    }




}
