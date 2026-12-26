package ch06;

/**
 * Task 2: Constructors, this(), and super()
 *
 * Practice syntax for:
 * - constructor overloading
 * - chaining constructors in the same class with this(...)
 * - calling a parent constructor explicitly with super(...)
 * - remembering that default constructors disappear once any constructor is declared
 */
class BaseAnimal {
    private final int age;
    private final String name;

    public BaseAnimal(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String describe() {
        return name + " (age " + age + ")";
    }
}

public class Task2_ConstructorsAndChaining extends BaseAnimal {
    private final String color;

    // TODO 1: Update this 3-arg constructor to call super(age, name) FIRST, then set this.color.
    public Task2_ConstructorsAndChaining(int age, String name, String color) {
        super(age, name);
        this.color = color;
    }

    // TODO 2: Add a 2-arg constructor (int age, String name) that delegates with this(age, name, "brown").

    // TODO 3: Add a no-arg constructor that delegates with this(1, "Unnamed", "white").

    public String fullInfo() {
        return describe() + ", color=" + color;
    }

    public static void main(String[] args) {
        // TODO 4: Instantiate using all three constructors and print fullInfo() for each.
        // TODO 5: In a comment, explain why this() and super() cannot both be in the same constructor.
        // TODO 6: In a comment, explain what happens if BaseAnimal had NO no-arg constructor and a subclass forgot super(...).
    }
}
