package ch06;

/**
 * Task 5: Abstract Classes & Concrete Subclasses
 *
 * Practice syntax for:
 * - declaring an abstract class with abstract + concrete methods + constructor
 * - multi-level abstract inheritance (Mammal -> Rhino -> BlackRhino)
 * - implementing all remaining abstract methods in the first concrete subclass
 * - calling overridden methods polymorphically via abstract parent reference
 */
abstract class CanineBase {
    private final String kind;

    // TODO 1: Notice this abstract class has a constructor! It runs when subclasses are instantiated.
    public CanineBase(String kind) {
        this.kind = kind;
    }

    public abstract String getSound();

    public void bark() {
        System.out.println(kind + " says: " + getSound());
    }
}

// TODO 2: Create a concrete class Fox extends CanineBase (pass "Fox" to super(...), return "Squeak!").

// TODO 3: Create a concrete class Wolf extends CanineBase (pass "Wolf" to super(...), return "Wooooooof!").

// TODO 4: Create abstract class ShapeBase with abstract double area();
//         and abstract class PolygonBase extends ShapeBase (no implementation needed yet).
//         Then create concrete class Square extends PolygonBase implementing area().

public class Task5_AbstractClasses {
    public static void main(String[] args) {
        // TODO 5: Create CanineBase c1 = new Fox(); CanineBase c2 = new Wolf();
        //         Call bark() on both.

        // TODO 6: Instantiate Square(5) via a ShapeBase reference and print area().
        //         (Bonus comment: explain why `new CanineBase("x")` won't compile.)
    }
}
