package ch07;

/**
 * Task 1: Interfaces — abstract, default, static & private methods
 *
 * Practice syntax for:
 * - implicit public static final constants
 * - default methods & resolving duplicate default methods with InterfaceName.super.method()
 * - static interface methods (called via InterfaceName.method())
 * - private static helper methods inside an interface
 */
interface Walk {
    int DEFAULT_MIN_SPEED = 1; // implicitly public static final

    default int getSpeed() {
        return validateSpeed(5);
    }

    static String info() {
        return "Walk interface (min=" + DEFAULT_MIN_SPEED + ")";
    }

    private static int validateSpeed(int s) {
        return Math.max(s, DEFAULT_MIN_SPEED);
    }
}

interface Run {
    default int getSpeed() {
        return 10;
    }
}

public class Task1_InterfacesAndDefaults implements Walk, Run {
    // TODO 1: Override getSpeed() (required because Walk and Run both define default getSpeed()).
    //         Return 1.
    @Override
    public int getSpeed() {
        return 0; // Replace with 1
    }

    // TODO 2: Add getWalkSpeed() returning Walk.super.getSpeed()
    //         and getRunSpeed() returning Run.super.getSpeed().

    public static void main(String[] args) {
        var cat = new Task1_InterfacesAndDefaults();

        // TODO 3: Print cat.getSpeed(), cat.getWalkSpeed(), and cat.getRunSpeed().
        // TODO 4: Print Walk.info() and Walk.DEFAULT_MIN_SPEED (notice static interface members require Walk.).
        // TODO 5: Add a small interface Schedule with default wakeUp() calling a private static checkTime(int hour).
        // TODO 6: In a comment, explain why default methods were added to Java (backward compatibility!).
    }
}
