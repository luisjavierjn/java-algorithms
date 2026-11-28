package Book.ThreeSum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void naiveApproachCase1() {
        Strategy sol = new NaiveApproach();

        var actual = sol.threeSum(new int[] {-1, 0, 1, 2, -1, -4});
        assertEquals(
                new HashSet<>(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1))),
                new HashSet<>(actual));
        assertEquals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)).size(), actual.size());
    }

    @Test
    void naiveApproachCase2() {
        Strategy sol = new NaiveApproach();

        var actual = sol.threeSum(new int[] {0, 0, 0, 0});
        assertEquals(new HashSet<>(List.of(List.of(0, 0, 0))), new HashSet<>(actual));
        assertEquals(List.of(List.of(0, 0, 0)).size(), actual.size());
    }

    @Test
    void naiveApproachCase3() {
        Strategy sol = new NaiveApproach();

        var actual = sol.threeSum(new int[] {Integer.MIN_VALUE, 0, Integer.MIN_VALUE});
        assertEquals(new HashSet<>(List.of()), new HashSet<>(actual));
        assertEquals(List.of().size(), actual.size());
    }

    @Test
    void twoPointersCase1() {
        Strategy sol = new TwoPointers();

        var actual = sol.threeSum(new int[] {-1, 0, 1, 2, -1, -4});
        assertEquals(
                new HashSet<>(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1))),
                new HashSet<>(actual));
        assertEquals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)).size(), actual.size());
    }

    @Test
    void twoPointersCase2() {
        Strategy sol = new TwoPointers();

        var actual = sol.threeSum(new int[] {0, 0, 0, 0});
        assertEquals(new HashSet<>(List.of(List.of(0, 0, 0))), new HashSet<>(actual));
        assertEquals(List.of(List.of(0, 0, 0)).size(), actual.size());
    }

    @Test
    void twoPointersCase3() {
        Strategy sol = new TwoPointers();

        var actual = sol.threeSum(new int[] {Integer.MIN_VALUE, 0, Integer.MIN_VALUE});
        assertEquals(new HashSet<>(List.of()), new HashSet<>(actual));
        assertEquals(List.of().size(), actual.size());
    }
}
