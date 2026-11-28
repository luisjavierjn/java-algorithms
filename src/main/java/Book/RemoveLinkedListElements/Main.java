package Book.RemoveLinkedListElements;

import java.util.*;

// Chapter 110: Remove Linked List Elements
// Remove all elements from a linked list of integers that have value val.
// Example result: "1 -> 2 -> 3 -> 4 -> 5".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.removeElements(list(1, 2, 6, 3, 4, 5, 6), 6));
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
