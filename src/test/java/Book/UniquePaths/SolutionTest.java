package Book.UniquePaths;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void depthFirstSearchCase1() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(28, sol.uniquePaths(3, 7));
    }

    @Test
    void depthFirstSearchCase2() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(1, sol.uniquePaths(1, 1));
    }

    @Test
    void dynamicProgrammingCase1() {
        Strategy sol = new DynamicProgramming();

        assertEquals(28, sol.uniquePaths(3, 7));
    }

    @Test
    void dynamicProgrammingCase2() {
        Strategy sol = new DynamicProgramming();

        assertEquals(1, sol.uniquePaths(1, 1));
    }
}
