package Book.NumberOfIslands;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                3,
                sol.numIslands(
                        new char[][] {
                            "11000".toCharArray(),
                            "11000".toCharArray(),
                            "00100".toCharArray(),
                            "00011".toCharArray()
                        }));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.numIslands(new char[][] {}));
    }
}
