package ch09;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Task 2: List Interface, Factory Methods & Array Conversions
 *
 * Practice syntax for:
 * - Arrays.asList() (fixed size, backed by array) vs List.of() / List.copyOf() (immutable)
 * - add(i, e), get(i), set(i, e), indexOf(), lastIndexOf(), replaceAll()
 * - Overloaded remove(int index) vs remove(Object o) with List<Integer>
 * - Converting List -> typed array via list.toArray(new String[0])
 */
public class Task2_ListAndFactoryMethods {
    public static void main(String[] args) {
        // 1. Factory methods comparison
        String[] array = new String[] {"a", "b", "c"};
        List<String> asList = Arrays.asList(array);
        List<String> of = List.of(array);
        List<String> copy = List.copyOf(asList);

        array[0] = "z";
        System.out.println("asList (reflects array): " + asList); // [z, b, c]
        System.out.println("of (immutable): " + of);              // [a, b, c]
        System.out.println("copy (immutable): " + copy);          // [a, b, c]

        asList.set(0, "x");
        System.out.println("array (reflects asList.set): " + Arrays.toString(array));

        // 2. Indexed operations & replaceAll
        List<String> states = new ArrayList<>();
        states.add("SD");
        states.add(0, "NY");
        states.set(1, "FL");
        System.out.println("states: " + states + ", get(0)=" + states.get(0));

        var numbers = Arrays.asList(1, 2, 3);
        numbers.replaceAll(x -> x * 2);
        System.out.println("doubled: " + numbers);

        // 3. Classic exam trap: remove(int) vs remove(Object)
        var nums = new LinkedList<Integer>();
        nums.add(3);
        nums.add(2);
        nums.add(1);
        nums.remove(2);                  // removes INDEX 2 (value 1) -> [3, 2]
        nums.remove(Integer.valueOf(2)); // removes VALUE 2           -> [3]
        System.out.println("after removes: " + nums);

        // TODO 1: Use indexOf("peacock"), lastIndexOf("peacock"), and indexOf("penguin")
        //         on List.of("peacock", "chicken", "peacock", "turkey").

        // TODO 2: Convert states to a String[] using states.toArray(new String[0]),
        //         clear states, and verify the array still holds its elements.

        // TODO 3: In a comment, compare Arrays.asList(), List.of(), and List.copyOf()
        //         for add / replace / delete permissions.
    }
}
