package Book.SearchInsertPosition;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void linearSearchCase1() {
        Strategy sol = new LinearSearch();

        assertEquals(1, sol.searchInsert(new int[] {1, 3, 5, 6}, 2));
    }

    @Test
    void linearSearchCase2() {
        Strategy sol = new LinearSearch();

        assertEquals(4, sol.searchInsert(new int[] {1, 3, 5, 6}, 7));
    }

    @Test
    void linearSearchCase3() {
        Strategy sol = new LinearSearch();

        assertEquals(0, sol.searchInsert(new int[] {}, 1));
    }

    @Test
    void binarySearchCase1() {
        Strategy sol = new BinarySearch();

        assertEquals(1, sol.searchInsert(new int[] {1, 3, 5, 6}, 2));
    }

    @Test
    void binarySearchCase2() {
        Strategy sol = new BinarySearch();

        assertEquals(4, sol.searchInsert(new int[] {1, 3, 5, 6}, 7));
    }

    @Test
    void binarySearchCase3() {
        Strategy sol = new BinarySearch();

        assertEquals(0, sol.searchInsert(new int[] {}, 1));
    }
}
