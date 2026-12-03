/*
 * Program     : Balanced Parentheses Checker Using Stack
 * Description : Validates whether an expression containing round, curly, and
 *               square brackets is properly matched and nested using an ArrayDeque stack.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParentheses {

    // Checks if opening and closing brackets form a valid pair
    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '{' && close == '}')
                || (open == '[' && close == ']');
    }

    // Verifies bracket balance in a single O(n) scan using a stack
    public static boolean checkBalanced(String expression) {
        // Treat null input as unbalanced
        if (expression == null) {
            return false;
        }

        Deque<Character> bracketStack = new ArrayDeque<>();

        // Process each character in the expression
        for (int i = 0; i < expression.length(); i++) {
            char symbol = expression.charAt(i);

            if (symbol == '(' || symbol == '{' || symbol == '[') {
                // Push opening brackets onto the stack
                bracketStack.push(symbol);
            } else if (symbol == ')' || symbol == '}' || symbol == ']') {
                // Closing bracket without an unmatched opener is invalid
                if (bracketStack.isEmpty()) {
                    return false;
                }

                // Pop the most recent opening bracket and check correspondence
                char latestOpen = bracketStack.pop();
                if (!isMatchingPair(latestOpen, symbol)) {
                    return false;
                }
            }
            // Non-bracket characters (like letters or operators) are ignored
        }

        // Expression is balanced only if no unmatched opening brackets remain
        return bracketStack.isEmpty();
    }

    public static void main(String[] args) {
        // Sample bracket expressions covering balanced and malformed cases
        String[] expressions = {
            "{[()()]}",
            "((a + b) * [c - d])",
            "{[(])}",
            "((()))]"
        };

        // Evaluate and print results for each expression
        for (String expr : expressions) {
            System.out.println("\"" + expr + "\" -> Balanced? " + checkBalanced(expr));
        }
    }
}
