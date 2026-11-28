package Book.RotateImage;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void intermediateArrayCase1() {
        Strategy sol = new IntermediateArray();
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        sol.rotate(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, matrix));
    }

    @Test
    void intermediateArrayCase2() {
        Strategy sol = new IntermediateArray();
        int[][] matrix = {{1}};
        sol.rotate(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{1}}, matrix));
    }

    @Test
    void inPlaceCase1() {
        Strategy sol = new InPlace();
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        sol.rotate(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, matrix));
    }

    @Test
    void inPlaceCase2() {
        Strategy sol = new InPlace();
        int[][] matrix = {{1}};
        sol.rotate(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{1}}, matrix));
    }
}
