package Book.MergeSortedArray;

import java.util.*;

// Chapter 19: Merge Sorted Array
// Given two sorted integer arrays A and B, merge B into A as one sorted array. Note: You may assume
// that A has enough space to hold additional elements from B. The number of elements initialized in
// A
// and B are m and n respectively.
// Example result: {1,2,2,3,5,6}.
public class Main {
    static Strategy sol1 = new RemainingElements();
    static Strategy sol2 = new FullLength();

    public static void main(String[] args) {
        {
            int[] values = new int[] {1, 2, 3, 0, 0, 0};
            sol1.merge(values, 3, new int[] {2, 5, 6}, 3);
            print(values);
        }
        {
            int[] values = new int[] {1, 2, 3, 0, 0, 0};
            sol2.merge(values, 3, new int[] {2, 5, 6}, 3);
            print(values);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
