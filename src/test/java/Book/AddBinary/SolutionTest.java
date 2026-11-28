package Book.AddBinary;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("100", sol.addBinary("11", "1"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("0", sol.addBinary("0", "0"));
    }
}
