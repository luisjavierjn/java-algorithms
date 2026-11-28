package Book.ValidParentheses;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.isValid("()[]{}"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.isValid("([)]"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(true, sol.isValid(""));
    }
}
