package Book.ThreeSumClosest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(2, sol.threeSumClosest(new int[] {-1, 2, 1, -4}, 1));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.threeSumClosest(new int[] {0, 0, 0}, 1));
    }
}
