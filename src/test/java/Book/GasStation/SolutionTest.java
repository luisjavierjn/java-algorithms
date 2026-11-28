package Book.GasStation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                3, sol.canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(-1, sol.canCompleteCircuit(new int[] {2, 3, 4}, new int[] {3, 4, 3}));
    }
}
