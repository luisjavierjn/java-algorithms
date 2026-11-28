package Book.SpiralMatrixII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertTrue(
                Arrays.deepEquals(
                        new int[][] {{1, 2, 3}, {8, 9, 4}, {7, 6, 5}}, sol.generateMatrix(3)));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertTrue(Arrays.deepEquals(new int[][] {}, sol.generateMatrix(0)));
    }
}
