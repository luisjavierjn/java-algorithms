package Book.LongestConsecutiveSequence;

import java.util.*;

// Chapter 25: Longest Consecutive Sequence
// Given an unsorted array of integers, find the length of the longest consecutive elements
// sequence.
// Example result: 4.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
