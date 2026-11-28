package Book.MergeTwoSortedLists;

import java.util.*;

// Chapter 103: Merge Two Sorted Lists
// Merge two sorted linked lists and return it as a new list. The new list should be made by
// splicing
// together the nodes of the first two lists.
// Example result: "1 -> 1 -> 2 -> 3 -> 4 -> 4".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.mergeTwoLists(list(1, 2, 4), list(1, 3, 4)));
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
