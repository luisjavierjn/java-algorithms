package Book.SearchA2DMatrix;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.searchMatrix(new int[][] {{1}}, 0));
    }
}
