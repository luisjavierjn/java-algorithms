package Book.RangeSumQuery2DImmutable;

import java.util.*;

// Chapter 96: Range Sum Query 2D Immutable
// Given a 2D matrix matrix, find the sum of the elements inside the rectangle defined by its upper
// left corner (row1, col1) and lower right corner (row2, col2).
public class Main {
    static NumMatrix sol =
            new NumMatrix(
                    new int[][] {
                        {3, 0, 1, 4, 2},
                        {5, 6, 3, 2, 1},
                        {1, 2, 0, 1, 5},
                        {4, 1, 0, 1, 7},
                        {1, 0, 3, 0, 5}
                    });

    public static void main(String[] args) {
        print(sol.sumRegion(2, 1, 4, 3));
        print(sol.sumRegion(1, 1, 2, 2));
        print(sol.sumRegion(1, 2, 2, 4));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
