package Book.GetTargetNumberUsingNumberList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.isReachable(new ArrayList<>(List.of(1, 2, 3, 4)), 24));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.isReachable(new ArrayList<>(List.of(1)), 2));
    }
}
