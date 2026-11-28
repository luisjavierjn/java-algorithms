package Book.RemoveDuplicatesFromSortedArrayII;

import java.util.*;

// Chapter 35: Remove Duplicates from Sorted Array II
// Remove duplicates from a sorted array in place, allowing each value at most twice.
// Example result: {1,1,2,2,3}.
public class Main {
    static Strategy sol1 = new NaiveApproach();
    static Strategy sol2 = new CorrectSolution();
    static Strategy sol3 = new TwoPointers();

    public static void main(String[] args) {
        {
            int[] values = new int[] {1, 1, 1, 2, 2, 3};
            int length = sol1.removeDuplicates(values);
            print(Arrays.copyOf(values, length));
        }
        {
            int[] values = new int[] {1, 1, 1, 2, 2, 3};
            int length = sol2.removeDuplicates(values);
            print(Arrays.copyOf(values, length));
        }
        {
            int[] values = new int[] {1, 1, 1, 2, 2, 3};
            int length = sol3.removeDuplicates(values);
            print(Arrays.copyOf(values, length));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
