package Book.ContainerWithMostWater;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(49, sol.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(1, sol.maxArea(new int[] {1, 1}));
    }
}
