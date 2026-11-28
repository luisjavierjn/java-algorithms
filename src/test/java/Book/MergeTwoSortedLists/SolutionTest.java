package Book.MergeTwoSortedLists;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                "1 -> 1 -> 2 -> 3 -> 4 -> 4",
                String.valueOf(sol.mergeTwoLists(list(1, 2, 4), list(1, 3, 4))));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("1", String.valueOf(sol.mergeTwoLists(null, list(1))));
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
