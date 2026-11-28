package Book.ShortestPalindrome;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("aaacecaaa", sol.shortestPalindrome("aacecaaa"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("dcbabcd", sol.shortestPalindrome("abcd"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals("", sol.shortestPalindrome(""));
    }
}
