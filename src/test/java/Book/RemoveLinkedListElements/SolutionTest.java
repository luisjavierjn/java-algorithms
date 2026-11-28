package Book.RemoveLinkedListElements;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                "1 -> 2 -> 3 -> 4 -> 5",
                String.valueOf(sol.removeElements(list(1, 2, 6, 3, 4, 5, 6), 6)));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertNull(sol.removeElements(list(7, 7), 7));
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
