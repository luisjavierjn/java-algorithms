package Book.TwoSum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void naiveApproachCase1() {
        Strategy sol = new NaiveApproach();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void naiveApproachCase2() {
        Strategy sol = new NaiveApproach();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void hashMapSolutionCase1() {
        Strategy sol = new HashMapSolution();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void hashMapSolutionCase2() {
        Strategy sol = new HashMapSolution();

        assertArrayEquals(new int[] {1, 2}, sol.twoSum(new int[] {3, 3}, 6));
    }
}
