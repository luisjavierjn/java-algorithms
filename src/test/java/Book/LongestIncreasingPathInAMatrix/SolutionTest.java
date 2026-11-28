package Book.LongestIncreasingPathInAMatrix;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void depthFirstSearchCase1() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(4, sol.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
    }

    @Test
    void depthFirstSearchCase2() {
        Strategy sol = new DepthFirstSearch();

        assertEquals(1, sol.longestIncreasingPath(new int[][] {{1}}));
    }

    @Test
    void memoizedDFSCase1() {
        Strategy sol = new MemoizedDFS();

        assertEquals(4, sol.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
    }

    @Test
    void memoizedDFSCase2() {
        Strategy sol = new MemoizedDFS();

        assertEquals(1, sol.longestIncreasingPath(new int[][] {{1}}));
    }
}
