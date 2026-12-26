package ch09;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Task 6: Generics — Classes, Records, Interfaces, Methods & Bounded Wildcards
 *
 * Practice syntax for:
 * - Generic class Crate<T>, generic record CrateRecord<T>, generic interface Shippable<T>
 * - Generic method <T> T identity(T t)
 * - Unbounded wildcard List<?>
 * - Upper-bounded wildcard List<? extends Number> (safe to read, cannot add)
 * - Lower-bounded wildcard List<? super String> / List<? super IOException> (safe to add!)
 */
public class Task6_GenericsAndWildcards {

    public static class Crate<T> {
        private T contents;
        public T lookInCrate() { return contents; }
        public void packCrate(T contents) { this.contents = contents; }
    }

    public record CrateRecord<T>(T contents) {
        @Override
        public T contents() {
            if (contents == null) throw new IllegalStateException("missing contents");
            return contents;
        }
    }

    public interface Shippable<T> {
        void ship(T t);
    }

    public static <T> T identity(T t) {
        return t;
    }

    public static void printList(List<?> list) {
        for (Object x : list) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static long total(List<? extends Number> list) {
        long count = 0;
        for (Number n : list) {
            count += n.longValue();
        }
        return count;
    }

    public static void addSound(List<? super String> list) {
        list.add("quack");
    }

    public static void main(String[] args) {
        Crate<String> crate = new Crate<>();
        crate.packCrate("Robot");
        System.out.println("Crate: " + crate.lookInCrate());

        CrateRecord<Integer> rec = new CrateRecord<>(42);
        System.out.println("CrateRecord: " + rec.contents());

        System.out.println("identity: " + identity("OCP 21"));

        // Unbounded wildcard accepts any List<T>
        printList(List.of("java", "generics", "wildcards"));

        // Upper-bounded wildcard (producer — read as Number)
        System.out.println("total(ints):    " + total(List.of(1, 2, 3, 4)));
        System.out.println("total(doubles): " + total(List.of(1.5, 2.5, 3.0)));

        // Lower-bounded wildcard (consumer — safe to add String)
        List<String> strings = new ArrayList<>(List.of("tweet"));
        List<Object> objects = new ArrayList<>(strings);
        addSound(strings);
        addSound(objects);
        System.out.println("strings: " + strings);
        System.out.println("objects: " + objects);

        // Lower-bounded supertype example
        List<? super IOException> exceptions = new ArrayList<Exception>();
        exceptions.add(new IOException("io"));
        exceptions.add(new FileNotFoundException("missing"));
        // exceptions.add(new Exception()); // DOES NOT COMPILE!
        System.out.println("exceptions size: " + exceptions.size());

        // TODO 1: Implement Shippable<String> with a lambda or concrete class and call ship("Package").
        // TODO 2: Write a generic method `<T> T first(List<? extends T> list)` and test it on List<String>.
        // TODO 3: In a comment, explain why `List<Object> objs = new ArrayList<Integer>();` does NOT compile.
    }
}
