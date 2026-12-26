package ch09;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Task 1: Common Collection APIs
 *
 * Practice syntax for:
 * - add(), remove(), isEmpty(), size(), clear(), contains()
 * - removeIf(Predicate) & forEach(Consumer)
 * - Iterator (hasNext / next)
 * - equals() differences between List (order-sensitive) and Set (order-insensitive)
 */
public class Task1_CommonCollectionAPIs {
    public static void main(String[] args) {
        // 1. add(): List allows duplicates, Set rejects them
        Collection<String> list = new ArrayList<>();
        System.out.println("List add 1: " + list.add("Sparrow")); // true
        System.out.println("List add 2: " + list.add("Sparrow")); // true

        Collection<String> set = new HashSet<>();
        System.out.println("Set add 1: " + set.add("Sparrow"));   // true
        System.out.println("Set add 2: " + set.add("Sparrow"));   // false

        // 2. remove(), isEmpty(), size(), contains(), clear()
        Collection<String> birds = new ArrayList<>();
        birds.add("hawk");
        birds.add("hawk");
        System.out.println("remove cardinal: " + birds.remove("cardinal")); // false
        System.out.println("remove hawk: " + birds.remove("hawk"));         // true (removes 1)
        System.out.println("contains hawk: " + birds.contains("hawk"));     // true
        System.out.println("size=" + birds.size() + ", isEmpty=" + birds.isEmpty());

        // TODO 1: Create a mutable ArrayList with ["Magician", "Assistant", "Audience"]
        //         and call removeIf(s -> s.startsWith("A")) to remove items starting with "A".

        // TODO 2: Print every remaining element using forEach(System.out::println).

        // TODO 3: Iterate through List.of("Annie", "Ripley") using an Iterator<String> (hasNext / next).

        // 3. equals(): List cares about order, Set does not
        var list1 = List.of(1, 2);
        var list2 = List.of(2, 1);
        var set1 = Set.of(1, 2);
        var set2 = Set.of(2, 1);
        System.out.println("list1.equals(list2): " + list1.equals(list2)); // false
        System.out.println("set1.equals(set2): " + set1.equals(set2));     // true
        System.out.println("list1.equals(set1): " + list1.equals(set1));   // false

        // TODO 4: Call birds.clear() and print size() and isEmpty().
        // TODO 5: In a comment, explain why `heights.add(null); int h = heights.get(0);` throws NullPointerException.
    }
}
