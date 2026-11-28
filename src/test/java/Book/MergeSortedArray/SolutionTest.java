package Book.MergeSortedArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void remainingElementsCase1() {
        Strategy sol = new RemainingElements();
        int[] values = new int[] {1, 2, 3, 0, 0, 0};
        sol.merge(values, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, values);
    }

    @Test
    void remainingElementsCase2() {
        Strategy sol = new RemainingElements();
        int[] values = new int[] {0};
        sol.merge(values, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, values);
    }

    @Test
    void fullLengthCase1() {
        Strategy sol = new FullLength();
        int[] values = new int[] {1, 2, 3, 0, 0, 0};
        sol.merge(values, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, values);
    }

    @Test
    void fullLengthCase2() {
        Strategy sol = new FullLength();
        int[] values = new int[] {0};
        sol.merge(values, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, values);
    }
}
