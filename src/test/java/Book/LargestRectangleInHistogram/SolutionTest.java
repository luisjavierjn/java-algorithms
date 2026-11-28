package Book.LargestRectangleInHistogram;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(10, sol.largestRectangleArea(new int[] {2, 1, 5, 6, 2, 3}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.largestRectangleArea(new int[] {}));
    }
}
