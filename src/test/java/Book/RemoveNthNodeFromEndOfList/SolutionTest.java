package Book.RemoveNthNodeFromEndOfList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void twoPassesCase1() {
        Strategy sol = new TwoPasses();

        assertEquals(
                "1 -> 2 -> 3 -> 5", String.valueOf(sol.removeNthFromEnd(list(1, 2, 3, 4, 5), 2)));
    }

    @Test
    void twoPassesCase2() {
        Strategy sol = new TwoPasses();

        assertNull(sol.removeNthFromEnd(list(1), 1));
    }

    @Test
    void onePassCase1() {
        Strategy sol = new OnePass();

        assertEquals(
                "1 -> 2 -> 3 -> 5", String.valueOf(sol.removeNthFromEnd(list(1, 2, 3, 4, 5), 2)));
    }

    @Test
    void onePassCase2() {
        Strategy sol = new OnePass();

        assertNull(sol.removeNthFromEnd(list(1), 1));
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
