package Book.PascalsTriangle;

import java.util.*;

// Chapter 55: Pascal’s Triangle
// Given numRows, generate the first numRows of Pascal’s triangle. For example, given numRows = 5,
// the
// result should be:
// Example result:
// List.of(List.of(1),List.of(1,1),List.of(1,2,1),List.of(1,3,3,1),List.of(1,4,6,4,1)).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.generate(5));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
