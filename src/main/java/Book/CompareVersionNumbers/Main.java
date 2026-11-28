package Book.CompareVersionNumbers;

import java.util.*;

// Chapter 53: Compare Version Numbers
// Compare Version Numbers
// Example result: 0.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.compareVersion("1.01", "1.001"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
