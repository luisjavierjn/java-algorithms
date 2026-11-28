package Book.RemoveNthNodeFromEndOfList;

import java.util.*;

// Chapter 114: Remove Nth Node From End of List
// Given a linked list, remove the nth node from the end of list and return its head.
// Example result: "1 -> 2 -> 3 -> 5".
public class Main {
    static Strategy sol1 = new TwoPasses();
    static Strategy sol2 = new OnePass();

    public static void main(String[] args) {
        print(sol1.removeNthFromEnd(list(1, 2, 3, 4, 5), 2));
        print(sol2.removeNthFromEnd(list(1, 2, 3, 4, 5), 2));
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
