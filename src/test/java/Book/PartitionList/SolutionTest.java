package Book.PartitionList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                "1 -> 2 -> 2 -> 4 -> 3 -> 5",
                String.valueOf(sol.partition(list(1, 4, 3, 2, 5, 2), 3)));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertNull(sol.partition(null, 3));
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
