package Book.ContainsDuplicate;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.containsDuplicate(new int[] {1, 2, 3, 1}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.containsDuplicate(new int[] {}));
    }
}
