package Book.SearchInRotatedSortedArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void recursiveCase1() {
        Strategy sol = new Recursive();

        assertEquals(4, sol.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    void recursiveCase2() {
        Strategy sol = new Recursive();

        assertEquals(-1, sol.search(new int[] {}, 3));
    }

    @Test
    void iterativeCase1() {
        Strategy sol = new Iterative();

        assertEquals(4, sol.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    void iterativeCase2() {
        Strategy sol = new Iterative();

        assertEquals(-1, sol.search(new int[] {}, 3));
    }
}
