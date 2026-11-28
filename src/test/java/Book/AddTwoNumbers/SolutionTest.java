package Book.AddTwoNumbers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                "7 -> 0 -> 8", String.valueOf(sol.addTwoNumbers(list(2, 4, 3), list(5, 6, 4))));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("0 -> 0 -> 1", String.valueOf(sol.addTwoNumbers(list(9, 9), list(1))));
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
