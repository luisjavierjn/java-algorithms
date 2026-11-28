package Book.UniquePaths;

import java.util.*;

// Chapter 86: Unique Paths
// A robot is located at the top-left corner of a m x n grid. It can only move either down or right
// at
// any point in time. The robot is trying to reach the bottom-right corner of the grid.
// Example result: 28.
public class Main {
    static Strategy sol1 = new DepthFirstSearch();
    static Strategy sol2 = new DynamicProgramming();

    public static void main(String[] args) {
        print(sol1.uniquePaths(3, 7));
        print(sol2.uniquePaths(3, 7));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
