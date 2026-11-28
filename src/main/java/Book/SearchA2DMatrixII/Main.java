package Book.SearchA2DMatrixII;

import java.util.*;

// Chapter 82: Search a 2D Matrix II
// Search a matrix with each row and each column sorted in ascending order.
// Example result: true.
public class Main {
    static Strategy sol1 = new DivideAndConquer();
    static Strategy sol2 = new Staircase();

    public static void main(String[] args) {
        print(sol1.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
        print(sol2.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
