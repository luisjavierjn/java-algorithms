package Book.KthLargestElementInAnArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void sortingCase1() {
        Strategy sol = new Sorting();

        assertEquals(5, sol.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
    }

    @Test
    void sortingCase2() {
        Strategy sol = new Sorting();

        assertEquals(2, sol.findKthLargest(new int[] {2, 2, 1}, 2));
    }

    @Test
    void quickSelectCase1() {
        Strategy sol = new QuickSelect();

        assertEquals(5, sol.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
    }

    @Test
    void quickSelectCase2() {
        Strategy sol = new QuickSelect();

        assertEquals(2, sol.findKthLargest(new int[] {2, 2, 1}, 2));
    }

    @Test
    void heapCase1() {
        Strategy sol = new Heap();

        assertEquals(5, sol.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
    }

    @Test
    void heapCase2() {
        Strategy sol = new Heap();

        assertEquals(2, sol.findKthLargest(new int[] {2, 2, 1}, 2));
    }
}
