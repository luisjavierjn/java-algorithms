package Book.RemoveDuplicatesFromSortedListII;

import java.util.*;

// Chapter 106: Remove Duplicates from Sorted List II
// Remove all values that occur more than once in a sorted linked list.
// Example result: "2 -> 3".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.deleteDuplicates(list(1, 1, 1, 2, 3)));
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
