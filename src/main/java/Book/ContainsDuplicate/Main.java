package Book.ContainsDuplicate;

import java.util.*;

// Chapter 31: Contains Duplicate
// Given an array of integers, find if the array contains any duplicates. Your function should
// return
// true if any value appears at least twice in the array, and it should return false if every
// element
// is distinct.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.containsDuplicate(new int[] {1, 2, 3, 1}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
