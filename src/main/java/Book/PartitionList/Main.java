package Book.PartitionList;

import java.util.*;

// Chapter 107: Partition List
// Given a linked list and a value x, partition it such that all nodes less than x come before nodes
// greater than or equal to x.
// Example result: "1 -> 2 -> 2 -> 4 -> 3 -> 5".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.partition(list(1, 4, 3, 2, 5, 2), 3));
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
