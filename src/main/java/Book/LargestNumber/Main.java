package Book.LargestNumber;

import java.util.*;

// Chapter 51: Largest Number
// Given a list of non negative integers, arrange them such that they form the largest number.
// Example result: "9534330".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.largestNumber(new int[] {3, 30, 34, 5, 9}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
