package ch06;

import java.util.ArrayList;
import java.util.List;

/**
 * Task 6: Creating a Truly Immutable Class
 *
 * Practice the 5-step immutability recipe:
 * 1. Mark the class final (so no mutable subclass can be created)
 * 2. Mark all fields private final
 * 3. Provide NO setters
 * 4. Do NOT return references to mutable internal objects
 * 5. Make a DEFENSIVE COPY of mutable inputs in the constructor
 */
public final class Task6_ImmutableClass {
    private final String species;
    private final List<String> favoriteFoods;

    public Task6_ImmutableClass(String species, List<String> favoriteFoods) {
        // TODO 1: Validate that favoriteFoods is not null and not empty (throw IllegalArgumentException if so).
        // TODO 2: Store this.species and a DEFENSIVE COPY: new ArrayList<>(favoriteFoods).
        this.species = species;
        this.favoriteFoods = favoriteFoods; // <-- Replace with defensive copy!
    }

    public String getSpecies() {
        return species;
    }

    public int getFoodCount() {
        return favoriteFoods.size();
    }

    public String getFoodItem(int index) {
        return favoriteFoods.get(index);
    }

    // TODO 3: Add a safe copy-on-read getter getFavoriteFoodsCopy() returning new ArrayList<>(favoriteFoods).

    public static void main(String[] args) {
        var inputFoods = new ArrayList<String>();
        inputFoods.add("Apples");
        inputFoods.add("Bamboo");

        var animal = new Task6_ImmutableClass("Panda", inputFoods);

        // TODO 4: Mutate inputFoods externally (clear() and add("Cookies")).
        //         Print animal.getFoodItem(0) — with the defensive copy it MUST still be "Apples"!

        // TODO 5: Call getFavoriteFoodsCopy(), mutate the returned copy, and verify animal is still unchanged.

        // TODO 6: In a comment, explain why marking a List field `private final` alone does NOT make a class immutable.
    }
}
