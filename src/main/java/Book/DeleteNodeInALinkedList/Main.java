package Book.DeleteNodeInALinkedList;

import java.util.*;

// Chapter 119: Delete Node in a Linked List
// Write a function to delete a node (except the tail) in a singly linked list, given only access to
// that node.
// Example result: "1 -> 2 -> 4".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            ListNode head = list(1, 2, 3, 4);
            sol.deleteNode(head.next.next);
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
