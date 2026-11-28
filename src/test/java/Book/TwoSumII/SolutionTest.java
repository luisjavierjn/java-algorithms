package Book.TwoSumII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {3, 3}, 6));
    }
}
