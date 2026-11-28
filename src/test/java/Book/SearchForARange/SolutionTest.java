package Book.SearchForARange;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertArrayEquals(new int[] {3, 4}, sol.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertArrayEquals(new int[] {-1, -1}, sol.searchRange(new int[] {}, 0));
    }
}
