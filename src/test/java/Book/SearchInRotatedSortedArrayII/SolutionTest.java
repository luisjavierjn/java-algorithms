package Book.SearchInRotatedSortedArrayII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 0));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 3));
    }
}
