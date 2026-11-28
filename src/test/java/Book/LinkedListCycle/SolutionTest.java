package Book.LinkedListCycle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(false, sol.hasCycle(list(1, 2, 3)));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.hasCycle(null));
    }

    @Test
    void solutionCase3() {
        Solution sol = new Solution();
        ListNode head = list(1, 2, 3);
        head.next.next.next = head.next;
        assertEquals(true, sol.hasCycle(head));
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
