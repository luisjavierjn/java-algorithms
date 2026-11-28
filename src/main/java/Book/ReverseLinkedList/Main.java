package Book.ReverseLinkedList;

import java.util.*;

// Chapter 112: Reverse Linked List
// Reverse Linked List
// Example result: "3 -> 2 -> 1".
public class Main {
    static Strategy sol1 = new Iterative();
    static Strategy sol2 = new Recursive();

    public static void main(String[] args) {
        print(sol1.reverseList(list(1, 2, 3)));
        print(sol2.reverseList(list(1, 2, 3)));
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
