package Book.ZigZagConversion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("PAHNAPLSIIGYIR", sol.convert("PAYPALISHIRING", 3));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("ABC", sol.convert("ABC", 1));
    }
}
