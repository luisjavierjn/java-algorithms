package Book.MinimumWindowSubstring;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("BANC", sol.minWindow("ADOBECODEBANC", "ABC"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("", sol.minWindow("a", "aa"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals("", sol.minWindow("a", ""));
    }
}
