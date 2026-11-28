package Book.FindPeakElement;

import java.util.*;

// Chapter 76: Find Peak Element
// A peak element is an element that is greater than its neighbors. Given an input array where
// num[i]
// /= num[i+1], find a peak element and return its index. The array may contain multiple peaks, in
// that
// case return the index to any one of the peaks is fine.
// Example result: 2.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.findPeakElement(new int[] {1, 2, 3, 1}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
