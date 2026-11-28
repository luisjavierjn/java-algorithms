package Book.KthLargestElementInAnArray;

import java.util.*;

// Chapter 7: Kth Largest Element in an Array
// Find the kth largest element in an unsorted array. Note that it is the kth largest element in the
// sorted order, not the kth distinct element.
// Example result: 5.
public class Main {
    static Strategy sol1 = new Sorting();
    static Strategy sol2 = new QuickSelect();
    static Strategy sol3 = new Heap();

    public static void main(String[] args) {
        print(sol1.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        print(sol2.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        print(sol3.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
