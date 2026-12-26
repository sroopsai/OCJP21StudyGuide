package ch08;

/**
 * Task 3: The 4 Types of Method References (::)
 *
 * Practice translating lambdas to method references:
 * 1. Static method:                     Math::round
 * 2. Instance method on specific obj:   str::startsWith, str::isEmpty
 * 3. Instance method on parameter:      String::isEmpty, String::startsWith
 * 4. Constructor reference:             String::new (0-arg and 1-arg contexts)
 */
public class Task3_MethodReferences {

    interface Converter { long round(double num); }
    interface StringStart { boolean beginningCheck(String prefix); }
    interface StringChecker { boolean check(); }
    interface StringParameterChecker { boolean check(String text); }
    interface StringTwoParameterChecker { boolean check(String text, String prefix); }
    interface EmptyStringCreator { String create(); }
    interface StringCopier { String copy(String value); }

    public static void main(String[] args) {
        // 1. Static method reference
        // TODO 1: Replace the lambda with Math::round and print converter.round(100.6).
        Converter converter = x -> Math.round(x);
        System.out.println("round: " + converter.round(100.1));

        // 2. Instance method on a particular object
        var zoo = "Zoo";
        // TODO 2: Replace with zoo::startsWith and print checks for "Z" and "A".
        StringStart starts = s -> zoo.startsWith(s);
        System.out.println("startsWith A: " + starts.beginningCheck("A"));

        var empty = "";
        // TODO 3: Replace with empty::isEmpty and print check().
        StringChecker isEmptyObj = () -> empty.isEmpty();
        System.out.println("empty check: " + isEmptyObj.check());

        // 3. Instance method on a parameter (determined at runtime)
        // TODO 4: Replace with String::isEmpty and print check("Zoo") and check("").
        StringParameterChecker isEmptyParam = s -> s.isEmpty();
        System.out.println("param isEmpty: " + isEmptyParam.check("Zoo"));

        // TODO 5: Replace with String::startsWith (1st param = receiver, 2nd param = argument).
        StringTwoParameterChecker twoParam = (s, p) -> s.startsWith(p);
        System.out.println("twoParam: " + twoParam.check("Zoo", "Z"));

        // 4. Constructor references (same String::new, different context!)
        // TODO 6: Replace both lambdas with String::new and verify both work.
        EmptyStringCreator creator = () -> new String();
        StringCopier copier = s -> new String(s);
        System.out.println("creator empty: " + creator.create().isEmpty());
        System.out.println("copier Zebra: " + copier.copy("Zebra").equals("Zebra"));
    }
}
