package Book.BasicCalculator;

import java.util.*;

// Chapter 62: Basic Calculator
// Implement a basic calculator to evaluate a simple expression string.
// Example result: 23.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.calculate("(1+(4+5+2)-3)+(6+8)"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
