/*
 * Program     : Evaluate Postfix (Reverse Polish Notation) Expression
 * Description : Evaluates an arithmetic expression supplied as postfix tokens
 *               supporting +, -, *, and / using an integer stack in O(n) time.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class EvaluatePostfix {

    // Evaluates a sequence of Reverse Polish Notation tokens and returns the integer result
    public static int computePostfix(String[] tokens) {
        // Reject null or empty token arrays
        if (tokens == null || tokens.length == 0) {
            throw new IllegalArgumentException("Token array must not be empty.");
        }

        Deque<Integer> operandStack = new ArrayDeque<>();

        // Scan tokens from left to right
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                // Pop right operand first, then left operand (order matters for - and /)
                int rightOperand = operandStack.pop();
                int leftOperand = operandStack.pop();
                int outcome;

                switch (token) {
                    case "+":
                        outcome = leftOperand + rightOperand;
                        break;
                    case "-":
                        outcome = leftOperand - rightOperand;
                        break;
                    case "*":
                        outcome = leftOperand * rightOperand;
                        break;
                    default:
                        // Guard against integer division by zero
                        if (rightOperand == 0) {
                            throw new ArithmeticException("Division by zero in postfix expression.");
                        }
                        outcome = leftOperand / rightOperand;
                        break;
                }

                // Push computed intermediate value back onto the stack
                operandStack.push(outcome);
            } else {
                // Parse numeric token and push onto operand stack
                operandStack.push(Integer.parseInt(token));
            }
        }

        // The sole remaining item on the stack is the final evaluated answer
        return operandStack.pop();
    }

    public static void main(String[] args) {
        // Example 1: ((2 + 1) * 3) = 9
        String[] exprOne = {"2", "1", "+", "3", "*"};
        // Example 2: (4 + (13 / 5)) = 6
        String[] exprTwo = {"4", "13", "5", "/", "+"};
        // Example 3: ((10 * (6 / ((9 + 3) * -11))) + 17) + 5 = 22
        String[] exprThree = {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"};

        System.out.println(Arrays.toString(exprOne) + " = " + computePostfix(exprOne));
        System.out.println(Arrays.toString(exprTwo) + " = " + computePostfix(exprTwo));
        System.out.println(Arrays.toString(exprThree) + " = " + computePostfix(exprThree));
    }
}
