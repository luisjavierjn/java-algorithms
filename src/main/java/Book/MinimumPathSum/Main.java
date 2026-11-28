package Book.MinimumPathSum;

import java.util.*;

// Chapter 85: Minimum Path Sum
// Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right
// which
// minimizes the sum of all numbers along its path.
// Example result: 7.
public class Main {
    static Strategy sol1 = new DepthFirstSearch();
    static Strategy sol2 = new DynamicProgramming();

    public static void main(String[] args) {
        print(sol1.minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
        print(sol2.minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
