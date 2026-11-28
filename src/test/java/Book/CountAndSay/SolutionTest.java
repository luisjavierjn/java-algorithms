package Book.CountAndSay;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("1211", sol.countAndSay(4));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("1", sol.countAndSay(1));
    }
}
