package ch06;

/**
 * Task 1: Inheritance, this, and super
 *
 * Practice syntax for:
 * - extending a parent class with extends
 * - protected vs private access from a subclass
 * - resolving parameter shadowing with this.field
 * - accessing a hidden parent field with super.field
 */
class Reptile {
    private final String secretCode = "R-01";
    protected int speed = 10;
    protected String label = "reptile";

    public String getSecretCode() {
        return secretCode;
    }
}

public class Task1_InheritanceAndSuper extends Reptile {
    protected int speed = 25; // Hides Reptile.speed

    public void setSpeed(int speed) {
        // TODO 1: Assign the parameter to the instance variable using this.speed.
    }

    public void printReport() {
        // TODO 2: Print this.speed (child) and super.speed (parent).
        // TODO 3: Print both this.label and super.label (both resolve to "reptile").
        // TODO 4: Print getSecretCode() (why can't we read secretCode directly? Explain in a comment).
    }

    public static void main(String[] args) {
        var croc = new Task1_InheritanceAndSuper();
        // TODO 5: Call setSpeed(40) and printReport().
        // TODO 6: In a comment, explain why `super.speed` works in an instance method but NOT in main().
    }
}
