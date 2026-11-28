package Book.SummaryRanges;

import java.util.*;

// Chapter 66: Summary Ranges
// Given a sorted integer array without duplicates, return the summary of its ranges for consecutive
// numbers.
// Example result: List.of("0->2","4->5","7").
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.summaryRanges(new int[] {0, 1, 2, 4, 5, 7}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
