package Book.SearchInsertPosition;

import java.util.*;

// Chapter 24: Search Insert Position
// Given a sorted array and a target value, return the index if the target is found. If not, return
// the
// index where it would be if it were inserted in order. You may assume no duplicates in the array.
// Example result: 1.
public class Main {
    static Strategy sol1 = new LinearSearch();
    static Strategy sol2 = new BinarySearch();

    public static void main(String[] args) {
        print(sol1.searchInsert(new int[] {1, 3, 5, 6}, 2));
        print(sol2.searchInsert(new int[] {1, 3, 5, 6}, 2));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
