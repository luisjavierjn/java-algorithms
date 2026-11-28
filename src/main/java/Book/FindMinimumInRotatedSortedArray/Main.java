package Book.FindMinimumInRotatedSortedArray;

import java.util.*;

// Chapter 41: Find Minimum in Rotated Sorted
// Find the minimum value in a rotated sorted array with distinct values.
// Example result: 1.
public class Main {
    static Strategy sol1 = new Recursive();
    static Strategy sol2 = new Iterative();

    public static void main(String[] args) {
        print(sol1.findMin(new int[] {3, 4, 5, 1, 2}));
        print(sol2.findMin(new int[] {3, 4, 5, 1, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
