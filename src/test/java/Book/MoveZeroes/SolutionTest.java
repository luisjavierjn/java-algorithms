package Book.MoveZeroes;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        int[] values = {0, 1, 0, 3, 12};
        sol.moveZeroes(values);
        assertArrayEquals(new int[] {1, 3, 12, 0, 0}, values);
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();
        int[] values = {};
        sol.moveZeroes(values);
        assertArrayEquals(new int[] {}, values);
    }
}
