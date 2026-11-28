package Book.RemoveDuplicatesFromSortedList;

import java.util.*;

// Chapter 105: Remove Duplicates from Sorted List
// Given a sorted linked list, delete all duplicates such that each element appear only once.
// Example result: "1 -> 2 -> 3".
public class Main {
    static Strategy sol1 = new Iterative();
    static Strategy sol2 = new TwoPointers();

    public static void main(String[] args) {
        print(sol1.deleteDuplicates(list(1, 1, 2, 3, 3)));
        print(sol2.deleteDuplicates(list(1, 1, 2, 3, 3)));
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
