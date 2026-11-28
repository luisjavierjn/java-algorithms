package Book.CompareVersionNumbers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(0, sol.compareVersion("1.01", "1.001"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(-1, sol.compareVersion("1.0", "1.0.1"));
    }
}
