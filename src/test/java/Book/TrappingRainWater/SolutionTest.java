package Book.TrappingRainWater;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(6, sol.trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.trap(new int[] {}));
    }
}
