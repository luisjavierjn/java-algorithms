package Book.PascalsTriangleII;

import java.util.*;

// Chapter 56: Pascal’s Triangle II
// Given an index k, return the kth row of the Pascal’s triangle. For example, when k = 3, the row
// is
// [1,3,3,1].
// Example result: List.of(1,3,3,1).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.getRow(3));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
