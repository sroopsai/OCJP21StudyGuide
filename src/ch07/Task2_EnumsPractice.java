package ch07;

/**
 * Task 2: Enums — Simple, Complex, switch & Methods
 *
 * Practice syntax for:
 * - values(), name(), ordinal(), valueOf()
 * - exhaustive switch expression over an enum (no default required!)
 * - complex enum with final field, private constructor, and method
 * - per-constant method overrides
 */
enum Season {
    WINTER("10am-3pm") {
        @Override
        public String mood() { return "Cozy"; }
    },
    SPRING("9am-5pm"),
    SUMMER("9am-7pm") {
        @Override
        public String mood() { return "Sunny"; }
    },
    FALL("9am-5pm");

    private final String hours;

    // Implicitly private constructor
    Season(String hours) {
        this.hours = hours;
    }

    public String getHours() {
        return hours;
    }

    public String mood() {
        return "Mild";
    }
}

public class Task2_EnumsPractice {
    // TODO 1: Write getWeather(Season s) using an exhaustive switch expression:
    //         SUMMER -> "Too hot", Season.WINTER -> "Too cold", SPRING, FALL -> "Just right".

    public static void main(String[] args) {
        // TODO 2: Loop through Season.values() and print name(), ordinal(), getHours(), and mood().
        // TODO 3: Parse Season.valueOf("SUMMER") and compare with == to Season.SUMMER.
        // TODO 4: Test what Season.valueOf("summer") throws (wrap in try/catch for IllegalArgumentException).
        // TODO 5: Call getWeather(...) for every Season value.
        // TODO 6: In a comment, explain why enum constructors cannot be public or protected.
    }
}
