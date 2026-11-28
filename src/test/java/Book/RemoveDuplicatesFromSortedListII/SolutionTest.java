package Book.RemoveDuplicatesFromSortedListII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("2 -> 3", String.valueOf(sol.deleteDuplicates(list(1, 1, 1, 2, 3))));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertNull(sol.deleteDuplicates(list(1, 1)));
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
