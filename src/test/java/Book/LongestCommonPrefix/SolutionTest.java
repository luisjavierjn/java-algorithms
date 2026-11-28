package Book.LongestCommonPrefix;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("fl", sol.longestCommonPrefix(new String[] {"flower", "flow", "flight"}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("", sol.longestCommonPrefix(new String[] {}));
    }
}
