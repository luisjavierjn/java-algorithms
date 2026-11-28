package Book.RectangleArea;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(45, sol.computeArea(-3, 0, 3, 4, 0, -1, 9, 2));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(2, sol.computeArea(0, 0, 1, 1, 1, 0, 2, 1));
    }
}
