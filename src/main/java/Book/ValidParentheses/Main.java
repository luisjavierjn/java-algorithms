package Book.ValidParentheses;

import java.util.*;

// Chapter 20: Valid Parentheses
// Validate a string containing parentheses (), brackets [] and braces {}.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.isValid("()[]{}"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
