package Book.InsertInterval;

import java.util.*;

// Chapter 11: Insert Interval
// Given a set of non-overlapping & sorted intervals, insert a new interval into the intervals
// (merge
// if necessary).
// Example result: "[[1, 5], [6, 9]]".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            ArrayList<Interval> intervals =
                    new ArrayList<>(Arrays.asList(new Interval(1, 3), new Interval(6, 9)));
            print(sol.insert(intervals, new Interval(2, 5)).toString());
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
