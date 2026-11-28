package Book.AddBinary;

import java.util.*;

// Chapter 28: Add Binary
// Given two binary strings, return their sum (also a binary string).
// Example result: "100".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.addBinary("11", "1"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
