package Book.NumberOfIslandsII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                List.of(1, 1, 2, 3, 1),
                sol.numIslands2(3, 3, new int[][] {{0, 0}, {0, 1}, {1, 2}, {2, 1}, {1, 1}}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(List.of(1, 1), sol.numIslands2(1, 1, new int[][] {{0, 0}, {0, 0}}));
    }
}
