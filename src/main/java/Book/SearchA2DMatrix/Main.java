package Book.SearchA2DMatrix;

import java.util.*;

// Chapter 81: Search a 2D Matrix
// Search a matrix whose rows are sorted and whose next row starts after the previous row ends.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
