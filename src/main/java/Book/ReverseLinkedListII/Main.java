package Book.ReverseLinkedListII;

import java.util.*;

// Chapter 113: Reverse Linked List II
// Reverse a linked list from position m to n. Do it in-place and in one-pass.
// Example result: "1 -> 4 -> 3 -> 2 -> 5".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.reverseBetween(list(1, 2, 3, 4, 5), 2, 4));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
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
