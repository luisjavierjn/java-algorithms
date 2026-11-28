package Book.RemoveDuplicatesFromSortedArrayII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void naiveApproachCase1() {
        Strategy sol = new NaiveApproach();
        int[] values = new int[] {1, 1, 1, 2, 2, 3};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 3}, Arrays.copyOf(values, length));
    }

    @Test
    void naiveApproachCase2() {
        Strategy sol = new NaiveApproach();
        int[] values = new int[] {1, 1, 1, 2};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2}, Arrays.copyOf(values, length));
    }

    @Test
    void naiveApproachCase3() {
        Strategy sol = new NaiveApproach();
        int[] values = new int[] {};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {}, Arrays.copyOf(values, length));
    }

    @Test
    void correctSolutionCase1() {
        Strategy sol = new CorrectSolution();
        int[] values = new int[] {1, 1, 1, 2, 2, 3};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 3}, Arrays.copyOf(values, length));
    }

    @Test
    void correctSolutionCase2() {
        Strategy sol = new CorrectSolution();
        int[] values = new int[] {1, 1, 1, 2};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2}, Arrays.copyOf(values, length));
    }

    @Test
    void correctSolutionCase3() {
        Strategy sol = new CorrectSolution();
        int[] values = new int[] {};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {}, Arrays.copyOf(values, length));
    }

    @Test
    void twoPointersCase1() {
        Strategy sol = new TwoPointers();
        int[] values = new int[] {1, 1, 1, 2, 2, 3};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2, 2, 3}, Arrays.copyOf(values, length));
    }

    @Test
    void twoPointersCase2() {
        Strategy sol = new TwoPointers();
        int[] values = new int[] {1, 1, 1, 2};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {1, 1, 2}, Arrays.copyOf(values, length));
    }

    @Test
    void twoPointersCase3() {
        Strategy sol = new TwoPointers();
        int[] values = new int[] {};
        int length = sol.removeDuplicates(values);
        assertArrayEquals(new int[] {}, Arrays.copyOf(values, length));
    }
}
