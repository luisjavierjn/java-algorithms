package Book.MergeIntervals;

import java.util.*;

// Chapter 10: Merge Intervals
// Given a collection of intervals, merge all overlapping intervals.
// Example result: "[[1, 6], [8, 10], [15, 18]]".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            ArrayList<Interval> intervals =
                    new ArrayList<>(
                            Arrays.asList(
                                    new Interval(1, 3),
                                    new Interval(2, 6),
                                    new Interval(8, 10),
                                    new Interval(15, 18)));
            print(sol.merge(intervals).toString());
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
