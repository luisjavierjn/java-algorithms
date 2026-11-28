package Book.SetMatrixZeroes;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        sol.setZeroes(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, matrix));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();
        int[][] matrix = {{0, 1}, {1, 1}};
        sol.setZeroes(matrix);
        assertTrue(Arrays.deepEquals(new int[][] {{0, 0}, {0, 1}}, matrix));
    }
}
