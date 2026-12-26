package ch05;

import java.util.Arrays;

/**
 * Task 2: final & Effectively Final Variables
 *
 * Practice syntax for:
 * - blank final local variable assigned in both if/else branches
 * - mutating the contents of a final object / array reference
 * - effectively final local variables (and why lambdas care)
 * - final instance variables initialized via declaration, instance initializer, and constructor
 */
public class Task2_FinalAndEffectivelyFinal {
    // TODO 4: Declare three final instance variables:
    //         - age (assigned inline, e.g., 10)
    //         - fishEaten (assigned in an instance initializer block { ... })
    //         - name (assigned in the constructor)

    public static void main(String[] args) {
        // TODO 1: Declare a blank final int rest;
        //         Assign it 5 if isWeekend is true, else 20. Print rest.
        boolean isWeekend = true;

        // TODO 2: Declare final int[] friends = new int[3];
        //         Update friends[0] = 7 and friends[2] = 9, then print Arrays.toString(friends).
        //         (Notice: mutating contents is allowed; reassigning friends is not!)

        // TODO 3: Given these local variables, add a comment stating which are effectively final:
        String animal = "Harry the Hippo";
        int size = 10;
        boolean wet;
        if (size > 100) size++;
        animal.substring(0);
        wet = true;
        System.out.println(animal + " | wet=" + wet + " | size=" + size);

        // TODO 5: Instantiate Task2_FinalAndEffectivelyFinal and print age, fishEaten, and name.

        // TODO 6: Bonus - create a Runnable lambda () -> System.out.println(animal) and run it
        //         to see effectively final in action.
    }
}
