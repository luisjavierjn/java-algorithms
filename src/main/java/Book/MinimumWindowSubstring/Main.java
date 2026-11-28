package Book.MinimumWindowSubstring;

import java.util.*;

// Chapter 39: Minimum Window Substring
// Given a string S and a string T, find the minimum window in S which will contain all the
// characters
// in T in complexity O(n).
// Example result: "BANC".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.minWindow("ADOBECODEBANC", "ABC"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
