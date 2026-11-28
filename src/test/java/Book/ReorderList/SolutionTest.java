package Book.ReorderList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        ListNode head = list(1, 2, 3, 4);
        sol.reorderList(head);
        assertEquals("1 -> 4 -> 2 -> 3", String.valueOf(head));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();
        ListNode head = list(1, 2, 3, 4, 5);
        sol.reorderList(head);
        assertEquals("1 -> 5 -> 2 -> 4 -> 3", String.valueOf(head));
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
