package Book.StringToInteger;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(-42, sol.atoi("  -42"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(Integer.MAX_VALUE, sol.atoi("2147483648"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(0, sol.atoi("   "));
    }

    @Test
    void solutionCase4() {
        Solution sol = new Solution();

        assertEquals(Integer.MIN_VALUE, sol.atoi("-91283472332"));
    }

    @Test
    void solutionCase5() {
        Solution sol = new Solution();

        assertEquals(4193, sol.atoi("4193 with words"));
    }
}
