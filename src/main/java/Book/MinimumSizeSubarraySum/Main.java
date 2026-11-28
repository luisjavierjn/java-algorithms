package Book.MinimumSizeSubarraySum;

import java.util.*;

// Chapter 23: Minimum Size Subarray Sum
// Given an array of n positive integers and a positive integer s, find the minimal length of a
// subarray of which the sum ≥ s. If there isn’t one, return 0 instead.
// Example result: 2.
public class Main {
    static Strategy sol1 = new SlidingWindow();
    static Strategy sol2 = new DeprecatedSlidingWindow();

    public static void main(String[] args) {
        print(sol1.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
        print(sol2.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
