package Book.Candy;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(5, sol.candy(new int[] {1, 0, 2}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(4, sol.candy(new int[] {1, 2, 2}));
    }
}
