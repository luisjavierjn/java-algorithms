package Book.LongestValidParentheses;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(2, sol.longestValidParentheses("(()"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(4, sol.longestValidParentheses(")()())"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(0, sol.longestValidParentheses(""));
    }
}
