package Book.LongestConsecutiveSequence;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(4, sol.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(1, sol.longestConsecutive(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(0, sol.longestConsecutive(new int[] {}));
    }
}
