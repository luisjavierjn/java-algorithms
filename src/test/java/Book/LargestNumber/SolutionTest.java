package Book.LargestNumber;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("9534330", sol.largestNumber(new int[] {3, 30, 34, 5, 9}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("0", sol.largestNumber(new int[] {0, 0}));
    }
}
