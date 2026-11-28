package Book.LongestCommonPrefix;

import java.util.*;

// Chapter 50: Longest Common Prefix
// Longest Common Prefix
// Example result: "fl".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.longestCommonPrefix(new String[] {"flower", "flow", "flight"}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
