package Book.FindMinimumInRotatedSortedArrayII;

import java.util.*;

// Chapter 42: Find Minimum in Rotated Sorted II
// Find the minimum value in a rotated sorted array that may contain duplicates.
// Example result: 1.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.findMin(new int[] {3, 4, 5, 1, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
