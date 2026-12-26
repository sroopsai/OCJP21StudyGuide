package ch09;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Task 5: Comparable, Comparator, binarySearch, Sequenced Collections & Unmodifiable Views
 *
 * Practice syntax for:
 * - Comparable<T>.compareTo(T) vs Comparator<T>.compare(T, T)
 * - Chained Comparators: Comparator.comparing(...).thenComparingInt(...).reversed()
 * - Collections.sort() & Collections.binarySearch() (on a SORTED list!)
 * - Java 21 SequencedCollection & SequencedMap (getFirst/getLast, reversed, pollFirstEntry)
 * - Collections.unmodifiableList/Map views (changes to backing collection still show!)
 */
public class Task5_SortingAndSequenced {

    public record Duck(String name, int weight) implements Comparable<Duck> {
        @Override
        public int compareTo(Duck d) {
            return name.compareTo(d.name);
        }

        @Override
        public String toString() {
            return name + "(" + weight + ")";
        }
    }

    public record Squirrel(int weight, String species) { }

    public static void main(String[] args) {
        // 1. Comparable vs Comparator
        var ducks = new ArrayList<Duck>();
        ducks.add(new Duck("Quack", 7));
        ducks.add(new Duck("Puddles", 10));
        Collections.sort(ducks);
        System.out.println("By name (Comparable): " + ducks);

        Comparator<Duck> byWeight = Comparator.comparingInt(Duck::weight);
        ducks.sort(byWeight);
        System.out.println("By weight (Comparator): " + ducks);

        // 2. Multi-field Comparator
        var squirrels = new ArrayList<>(List.of(
                new Squirrel(12, "Red"),
                new Squirrel(8, "Gray"),
                new Squirrel(5, "Red")
        ));
        Comparator<Squirrel> multi = Comparator.comparing(Squirrel::species)
                .thenComparingInt(Squirrel::weight);
        squirrels.sort(multi);
        System.out.println("Multi-field sorted: " + squirrels);

        // 3. binarySearch() requires sorted list
        List<Integer> nums = Arrays.asList(6, 9, 1, 8);
        Collections.sort(nums); // [1, 6, 8, 9]
        System.out.println("binarySearch(6): " + Collections.binarySearch(nums, 6)); // 1
        System.out.println("binarySearch(3): " + Collections.binarySearch(nums, 3)); // -2

        // 4. Java 21 SequencedCollection & SequencedMap
        SequencedCollection<String> visitors = new ArrayList<>(List.of("Huey", "Dewey", "Louie"));
        System.out.println("First=" + visitors.getFirst() + ", Last=" + visitors.getLast());
        System.out.println("Reversed view: " + visitors.reversed());

        SequencedMap<Integer, String> cats = new TreeMap<>();
        cats.put(3, "Snowball");
        cats.put(2, "Sugar");
        cats.put(1, "Minnie Mouse");
        System.out.println("pollFirstEntry: " + cats.pollFirstEntry()); // 1=Minnie Mouse

        // TODO 1: Create a TreeSet<Squirrel> passing `multi` Comparator (otherwise ClassCastException!).
        var squirrelSet = new TreeSet<Squirrel>(multi);
        squirrelSet.addAll(squirrels);
        System.out.println("TreeSet<Squirrel>: " + squirrelSet);

        // TODO 2: Create a backing ArrayList + Collections.unmodifiableList(backing) view.
        //         Modify `backing` and print the view to see the live change.
        //         Confirm calling view.add(...) throws UnsupportedOperationException.
    }
}
