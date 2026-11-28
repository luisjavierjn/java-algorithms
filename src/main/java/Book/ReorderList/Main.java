package Book.ReorderList;

import java.util.*;

// Chapter 100: Reorder List
// Given a singly linked list L: L0→L1→ ... →Ln-1→Ln, reorder it to: L0→Ln→L1→Ln- 1→L2→Ln-2→...
// Example result: "1 -> 4 -> 2 -> 3".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            ListNode head = list(1, 2, 3, 4);
            sol.reorderList(head);
            print(String.valueOf(head));
        }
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
