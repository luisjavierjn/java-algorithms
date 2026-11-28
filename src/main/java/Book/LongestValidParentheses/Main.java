package Book.LongestValidParentheses;

import java.util.*;

// Chapter 21: Longest Valid Parentheses
// Given a string containing just the characters ’(’ and ’)’, find the length of the longest valid
// (well-formed) parentheses substring.
// Example result: 2.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.longestValidParentheses("(()"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
