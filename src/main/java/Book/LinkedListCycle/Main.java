package Book.LinkedListCycle;

import java.util.*;

// Chapter 101: Linked List Cycle
// Given a linked list, determine if it has a cycle in it.
// Example result: false.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.hasCycle(list(1, 2, 3)));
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
