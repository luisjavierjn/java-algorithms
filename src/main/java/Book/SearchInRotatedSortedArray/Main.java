package Book.SearchInRotatedSortedArray;

import java.util.*;

// Chapter 43: Search in Rotated Sorted Array
// Suppose a sorted array is rotated at some pivot unknown to you beforehand. (i.e., 0 1 2 4 5 6 7
// might become 4 5 6 7 0 1 2).
// Example result: 4.
public class Main {
    static Strategy sol1 = new Recursive();
    static Strategy sol2 = new Iterative();

    public static void main(String[] args) {
        print(sol1.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
        print(sol2.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
