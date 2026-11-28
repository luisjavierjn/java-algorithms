package Book.IncreasingTripletSubsequence;

import java.util.*;

// Chapter 67: Increasing Triplet Subsequence
// Given an unsorted array return whether an increasing subsequence of length 3 exists or not in the
// array.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.increasingTriplet(new int[] {1, 2, 3, 4, 5}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
