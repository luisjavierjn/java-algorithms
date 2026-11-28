package Book.SpiralMatrixII;

import java.util.*;

// Chapter 80: Spiral Matrix II
// Given an integer n, generate a square matrix filled with elements from 1 to n2 in spiral order.
// For
// example, given n = 4,
// Example result: {{1,2,3},{8,9,4},{7,6,5}}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.generateMatrix(3));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
