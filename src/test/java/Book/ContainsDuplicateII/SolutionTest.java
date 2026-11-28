package Book.ContainsDuplicateII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void minimumGapCase1() {
        Strategy sol = new MinimumGap();

        assertEquals(true, sol.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
    }

    @Test
    void minimumGapCase2() {
        Strategy sol = new MinimumGap();

        assertEquals(false, sol.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 2));
    }

    @Test
    void minimumGapCase3() {
        Strategy sol = new MinimumGap();

        assertEquals(false, sol.containsNearbyDuplicate(new int[] {1, 1}, 0));
    }

    @Test
    void hashMapSolutionCase1() {
        Strategy sol = new HashMapSolution();

        assertEquals(true, sol.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
    }

    @Test
    void hashMapSolutionCase2() {
        Strategy sol = new HashMapSolution();

        assertEquals(false, sol.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 2));
    }

    @Test
    void hashMapSolutionCase3() {
        Strategy sol = new HashMapSolution();

        assertEquals(false, sol.containsNearbyDuplicate(new int[] {1, 1}, 0));
    }
}
