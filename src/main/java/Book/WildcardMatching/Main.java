package Book.WildcardMatching;

import java.util.*;

// Chapter 8: Wildcard Matching
// Implement wildcard pattern matching with support for ’?’ and ’*’.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.isMatch("aab", "*ab"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
