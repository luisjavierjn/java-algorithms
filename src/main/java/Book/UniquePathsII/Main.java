package Book.UniquePathsII;

import java.util.*;

// Chapter 87: Unique Paths II
// Now consider if some obstacles are added to the grids. How many unique paths would there be?
// Example result: 2.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.uniquePathsWithObstacles(new int[][] {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
