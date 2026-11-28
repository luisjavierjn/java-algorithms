package Book.WildcardMatching;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.isMatch("aab", "*ab"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.isMatch("acdcb", "a*c?b"));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();

        assertEquals(true, sol.isMatch("", "*"));
    }
}
