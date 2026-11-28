package Book.PascalsTriangleII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(List.of(1, 3, 3, 1), sol.getRow(3));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(List.of(1), sol.getRow(0));
    }
}
