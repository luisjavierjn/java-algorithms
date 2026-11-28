package Book.RemoveDuplicatesFromSortedArray;

import java.util.*;

// Chapter 34: Remove Duplicates from Sorted Array
// Given a sorted array, remove the duplicates in place such that each element appear only once and
// return the new length. Do not allocate extra space for another array, you must do this in place
// with
// constant memory.
public class Main {
    static InPlace sol1 = new InPlace();
    static CopyArray sol2 = new CopyArray();
    static CountUnique sol3 = new CountUnique();

    public static void main(String[] args) {
        {
            int[] values = {1, 2, 2, 3, 3};
            print(Arrays.copyOf(values, sol1.removeDuplicatesNaive(values)));
        }
        {
            int[] values = {1, 2, 2, 3, 3};
            print(sol2.removeDuplicates(values));
        }
        {
            int[] values = {1, 2, 2, 3, 3};
            print(sol3.countUnique(values));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
