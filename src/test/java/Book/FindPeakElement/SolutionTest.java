package Book.FindPeakElement;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(2, sol.findPeakElement(new int[] {1, 2, 3, 1}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.findPeakElement(new int[] {1}));
    }
}
