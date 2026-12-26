package ch09;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;

/**
 * Task 4: Map Operations & merge()
 *
 * Practice syntax for:
 * - HashMap vs LinkedHashMap vs TreeMap
 * - Map.of(), Map.ofEntries(Map.entry(...)), Map.copyOf()
 * - containsKey(), containsValue(), keySet(), values(), entrySet(), forEach((k, v) -> ...)
 * - getOrDefault(), replace(), replaceAll(), putIfAbsent()
 * - merge(key, value, BiFunction) — all 4 scenarios!
 */
public class Task4_MapOperations {
    private static void addElementsAndPrint(String label, Map<String, String> map) {
        map.put("koala", "bamboo");
        map.put("lion", "meat");
        map.put("giraffe", "leaf");
        System.out.println(label + ": " + map.keySet());
    }

    public static void main(String[] args) {
        addElementsAndPrint("HashMap      ", new HashMap<>());
        addElementsAndPrint("LinkedHashMap", new LinkedHashMap<>());
        addElementsAndPrint("TreeMap      ", new TreeMap<>());

        // Immutable Map factories
        var immutable = Map.ofEntries(
                Map.entry("key1", "value1"),
                Map.entry("key2", "value2")
        );
        System.out.println("Map.ofEntries: " + immutable);

        // getOrDefault, replace, replaceAll
        Map<Integer, Integer> scores = new HashMap<>();
        scores.put(1, 2);
        scores.put(2, 4);
        System.out.println("getOrDefault(99, 0): " + scores.getOrDefault(99, 0));
        scores.replace(2, 10);
        scores.replaceAll((k, v) -> k + v);
        System.out.println("after replaceAll: " + scores);

        // putIfAbsent (treats null value as absent!)
        Map<String, String> favorites = new HashMap<>();
        favorites.put("Jenny", "Bus Tour");
        favorites.put("Tom", null);
        favorites.putIfAbsent("Jenny", "Tram");
        favorites.putIfAbsent("Sam", "Tram");
        favorites.putIfAbsent("Tom", "Tram");
        System.out.println("putIfAbsent: " + favorites);

        // merge(): keeps longest name
        BiFunction<String, String, String> longest = (v1, v2) -> v1.length() > v2.length() ? v1 : v2;
        favorites.merge("Jenny", "Skyride", longest); // stays "Bus Tour"
        favorites.merge("Tom", "Skyride", longest);   // becomes "Skyride"
        System.out.println("after merge: " + favorites);

        // TODO 1: Iterate over `favorites` using forEach((k, v) -> ...) AND using entrySet().

        // TODO 2: Test merge() when the key is missing and when the existing value is null
        //         (verify mapper is NOT called so no NullPointerException happens).

        // TODO 3: Test merge() when the mapper returns null — confirm the key is REMOVED from the map.
    }
}
