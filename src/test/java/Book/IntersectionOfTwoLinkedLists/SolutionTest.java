package Book.IntersectionOfTwoLinkedLists;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        ListNode shared = list(8, 9);
        ListNode first = list(1);
        first.next = shared;
        ListNode second = list(2, 3);
        second.next.next = shared;
        assertEquals(true, sol.getIntersectionNode(first, second) == shared);
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertNull(sol.getIntersectionNode(list(1), list(1)));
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
