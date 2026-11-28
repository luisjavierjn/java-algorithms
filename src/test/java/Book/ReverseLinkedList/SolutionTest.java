package Book.ReverseLinkedList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void iterativeCase1() {
        Strategy sol = new Iterative();

        assertEquals("3 -> 2 -> 1", String.valueOf(sol.reverseList(list(1, 2, 3))));
    }

    @Test
    void iterativeCase2() {
        Strategy sol = new Iterative();

        assertNull(sol.reverseList(null));
    }

    @Test
    void recursiveCase1() {
        Strategy sol = new Recursive();

        assertEquals("3 -> 2 -> 1", String.valueOf(sol.reverseList(list(1, 2, 3))));
    }

    @Test
    void recursiveCase2() {
        Strategy sol = new Recursive();

        assertNull(sol.reverseList(null));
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
