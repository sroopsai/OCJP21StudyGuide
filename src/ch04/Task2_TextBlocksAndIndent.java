package ch04;

/**
 * Task 2: Text Blocks & Indentation
 *
 * Practice syntax for:
 * - text blocks (""")
 * - indent(positive), indent(0), indent(negative)
 * - stripIndent()
 * - observing trailing newline normalization in length()
 */
public class Task2_TextBlocksAndIndent {
    public static void main(String[] args) {
        // TODO 1: Create a text block representing:
        //         a
        //          b
        //         c
        //         (no trailing newline after c) and print its length().

        // TODO 2: Create the similar string using concatenation with 1 leading space per line:
        //         " a\n" + "  b\n" + " c"
        //         Print its length().

        // TODO 3: Print block.indent(1).length() and verify why it increases by 4 instead of 3.

        // TODO 4: Print concat.indent(-1).length() and concat.indent(-4).length().

        // TODO 5: Print concat.stripIndent().length() and compare it with indent(-1).

        // TODO 6: Bonus - create a small JSON snippet using a text block and format a value in with .formatted(...).
    }
}
