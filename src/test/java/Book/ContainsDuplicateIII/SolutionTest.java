package Book.ContainsDuplicateIII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void orderedSetCase1() {
        Strategy sol = new OrderedSet();

        assertEquals(true, sol.containsNearbyAlmostDuplicate(new int[] {1, 2, 3, 1}, 3, 0));
    }

    @Test
    void orderedSetCase2() {
        Strategy sol = new OrderedSet();

        assertEquals(false, sol.containsNearbyAlmostDuplicate(new int[] {1, 5, 9, 1, 5, 9}, 2, 3));
    }

    @Test
    void orderedSetCase3() {
        Strategy sol = new OrderedSet();

        assertEquals(
                false,
                sol.containsNearbyAlmostDuplicate(
                        new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, 1, Integer.MAX_VALUE));
    }

    @Test
    void sortedSubsetCase1() {
        Strategy sol = new SortedSubset();

        assertEquals(true, sol.containsNearbyAlmostDuplicate(new int[] {1, 2, 3, 1}, 3, 0));
    }

    @Test
    void sortedSubsetCase2() {
        Strategy sol = new SortedSubset();

        assertEquals(false, sol.containsNearbyAlmostDuplicate(new int[] {1, 5, 9, 1, 5, 9}, 2, 3));
    }

    @Test
    void sortedSubsetCase3() {
        Strategy sol = new SortedSubset();

        assertEquals(
                false,
                sol.containsNearbyAlmostDuplicate(
                        new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, 1, Integer.MAX_VALUE));
    }
}
