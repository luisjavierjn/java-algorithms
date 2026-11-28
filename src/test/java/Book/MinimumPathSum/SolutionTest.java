package Book.MinimumPathSum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void depthFirstSearchCase1() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(7, sol.minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    }

    @Test
    void depthFirstSearchCase2() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(5, sol.minPathSum(new int[][] {{5}}));
    }

    @Test
    void dynamicProgrammingCase1() {
        Strategy sol = new DynamicProgramming();

        assertEquals(7, sol.minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    }

    @Test
    void dynamicProgrammingCase2() {
        Strategy sol = new DynamicProgramming();

        assertEquals(5, sol.minPathSum(new int[][] {{5}}));
    }
}
