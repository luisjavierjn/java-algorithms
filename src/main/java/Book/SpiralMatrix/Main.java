package Book.SpiralMatrix;

import java.util.*;

// Chapter 79: Spiral Matrix
// Given a matrix of m x n elements (m rows, n columns), return all elements of the matrix in spiral
// order.
// Example result: List.of(1,2,3,6,9,8,7,4,5).
public class Main {
    static Strategy sol1 = new Iterative();
    static Strategy sol2 = new Recursive();

    public static void main(String[] args) {
        print(sol1.spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        print(sol2.spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
