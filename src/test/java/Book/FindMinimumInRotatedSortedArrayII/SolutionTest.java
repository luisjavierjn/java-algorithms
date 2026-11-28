package Book.FindMinimumInRotatedSortedArrayII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(1, sol.findMin(new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(1, sol.findMin(new int[] {1}));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(0, sol.findMin(new int[] {2, 2, 2, 0, 1}));
    }
}
