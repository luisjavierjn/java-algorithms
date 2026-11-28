package Book.IncreasingTripletSubsequence;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.increasingTriplet(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.increasingTriplet(new int[] {5, 4, 3, 2, 1}));
    }
}
