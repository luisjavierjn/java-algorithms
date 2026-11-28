package Book.RotateImage;

import java.util.*;

// Chapter 83: Rotate Image
// You are given an n x n 2D matrix representing an image.
// Example result: {{7,4,1},{8,5,2},{9,6,3}}.
public class Main {
    static Strategy sol1 = new IntermediateArray();
    static Strategy sol2 = new InPlace();

    public static void main(String[] args) {
        {
            int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
            sol1.rotate(matrix);
            print(matrix);
        }
        {
            int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
            sol2.rotate(matrix);
            print(matrix);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
