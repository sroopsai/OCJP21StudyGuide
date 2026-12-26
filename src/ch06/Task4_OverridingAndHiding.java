package ch06;

/**
 * Task 4: Overriding, Static Hiding & Variable Hiding
 *
 * Practice syntax for:
 * - @Override annotation
 * - covariant return types (CharSequence -> String)
 * - calling super.method() inside an override
 * - static method hiding vs instance overriding
 * - variable hiding (depends on reference type!)
 */
class ParentBeast {
    protected boolean hasFur = false;

    protected CharSequence getLabel() {
        return "ParentBeast";
    }

    public double averageWeight() {
        return 50.0;
    }

    public static void whoAmI() {
        System.out.println("static ParentBeast");
    }
}

public class Task4_OverridingAndHiding extends ParentBeast {
    protected boolean hasFur = true; // Variable hiding!

    // TODO 1: Override getLabel() with @Override and covariant return type String returning "ChildBeast".

    // TODO 2: Override averageWeight() with @Override returning super.averageWeight() + 20.

    // TODO 3: Hide the static method whoAmI() to print "static ChildBeast".

    public static void main(String[] args) {
        // TODO 4: Create Task4_OverridingAndHiding child = new Task4_OverridingAndHiding();
        //         Store it also as ParentBeast parent = child;

        // TODO 5: Print child.getLabel() and parent.getLabel() (both use overridden child version!).
        //         Print child.averageWeight() and parent.averageWeight().

        // TODO 6: Print child.hasFur vs parent.hasFur AND call child.whoAmI() vs parent.whoAmI()
        //         to observe hiding depends on the REFERENCE type.
    }
}
