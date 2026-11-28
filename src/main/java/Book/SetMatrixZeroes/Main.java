package Book.SetMatrixZeroes;

import java.util.*;

// Chapter 78: Set Matrix Zeroes
// Given a m * n matrix, if an element is 0, set its entire row and column to 0. Do it in place.
// Example result: {{1,0,1},{0,0,0},{1,0,1}}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
            sol.setZeroes(matrix);
            print(matrix);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
