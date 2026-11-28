package Book.SearchInRotatedSortedArrayII;

import java.util.*;

// Chapter 44: Search in Rotated Sorted Array II
// Follow up for "Search in Rotated Sorted Array": what if duplicates are allowed? Write a function
// to
// determine if a given target is in the array.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 0));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
