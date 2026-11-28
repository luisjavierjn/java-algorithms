package Book.RemoveElement;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        int[] values = {3, 2, 2, 3};
        int length = sol.removeElement(values, 3);
        assertArrayEquals(new int[] {2, 2}, Arrays.copyOf(values, length));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.removeElement(new int[] {}, 1));
    }
}
