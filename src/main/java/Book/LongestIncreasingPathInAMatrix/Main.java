package Book.LongestIncreasingPathInAMatrix;

import java.util.*;

// Chapter 97: Longest Increasing Path in a Matrix
// Given an integer matrix, find the length of the longest increasing path.
// Example result: 4.
public class Main {
    static Strategy sol1 = new DepthFirstSearch();
    static Strategy sol2 = new MemoizedDFS();

    public static void main(String[] args) {
        print(sol1.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
        print(sol2.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
