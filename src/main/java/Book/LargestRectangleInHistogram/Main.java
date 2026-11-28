package Book.LargestRectangleInHistogram;

import java.util.*;

// Chapter 49: Largest Rectangle in Histogram
// Given n non-negative integers representing the histogram’s bar height where the width of each bar
// is
// 1, find the area of largest rectangle in the histogram.
// Example result: 10.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.largestRectangleArea(new int[] {2, 1, 5, 6, 2, 3}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
