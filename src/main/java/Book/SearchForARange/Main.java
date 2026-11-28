package Book.SearchForARange;

import java.util.*;

// Chapter 61: Search for a Range
// Given a sorted array of integers, find the starting and ending position of a given target value.
// Your algorithm’s runtime complexity must be in the order of O(log n). If the target is not found
// in
// the array, return [-1, -1]. For example, given [5, 7, 7, 8, 8, 10] and target value 8, return [3,
// 4].
// Example result: {3,4}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
