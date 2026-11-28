package Book.OddEvenLinkedList;

import java.util.*;

// Chapter 104: Odd Even Linked List
// Odd Even Linked List
// Example result: "1 -> 3 -> 5 -> 2 -> 4".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.oddEvenList(list(1, 2, 3, 4, 5)));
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
