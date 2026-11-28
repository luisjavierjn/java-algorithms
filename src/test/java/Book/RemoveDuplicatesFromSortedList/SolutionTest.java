package Book.RemoveDuplicatesFromSortedList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void iterativeCase1() {
        Strategy sol = new Iterative();

        assertEquals("1 -> 2 -> 3", String.valueOf(sol.deleteDuplicates(list(1, 1, 2, 3, 3))));
    }

    @Test
    void iterativeCase2() {
        Strategy sol = new Iterative();

        assertNull(sol.deleteDuplicates(null));
    }

    @Test
    void twoPointersCase1() {
        Strategy sol = new TwoPointers();

        assertEquals("1 -> 2 -> 3", String.valueOf(sol.deleteDuplicates(list(1, 1, 2, 3, 3))));
    }

    @Test
    void twoPointersCase2() {
        Strategy sol = new TwoPointers();

        assertNull(sol.deleteDuplicates(null));
    }

    private static ListNode list(int... values) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }
}
