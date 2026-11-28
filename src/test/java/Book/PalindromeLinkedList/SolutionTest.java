package Book.PalindromeLinkedList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void reversedCopyCase1() {
        Strategy sol = new ReversedCopy();

        assertEquals(true, sol.isPalindrome(list(1, 2, 2, 1)));
    }

    @Test
    void reversedCopyCase2() {
        Strategy sol = new ReversedCopy();

        assertEquals(false, sol.isPalindrome(list(1, 2)));
    }

    @Test
    void reverseHalfCase1() {
        Strategy sol = new ReverseHalf();

        assertEquals(true, sol.isPalindrome(list(1, 2, 2, 1)));
    }

    @Test
    void reverseHalfCase2() {
        Strategy sol = new ReverseHalf();

        assertEquals(false, sol.isPalindrome(list(1, 2)));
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
