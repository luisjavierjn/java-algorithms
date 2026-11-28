package Book.FindMinimumInRotatedSortedArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void recursiveCase1() {
        Strategy sol = new Recursive();

        assertEquals(1, sol.findMin(new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void recursiveCase2() {
        Strategy sol = new Recursive();

        assertEquals(1, sol.findMin(new int[] {1}));
    }

    @Test
    void iterativeCase1() {
        Strategy sol = new Iterative();

        assertEquals(1, sol.findMin(new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void iterativeCase2() {
        Strategy sol = new Iterative();

        assertEquals(1, sol.findMin(new int[] {1}));
    }
}
