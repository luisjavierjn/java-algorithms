package Book.IntersectionOfTwoLinkedLists;

import java.util.*;

// Chapter 109: Intersection of Two Linked Lists
// Intersection of Two Linked Lists
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            ListNode shared = list(8, 9);
            ListNode first = list(1);
            first.next = shared;
            ListNode second = list(2, 3);
            second.next.next = shared;
            print(sol.getIntersectionNode(first, second) == shared);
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
