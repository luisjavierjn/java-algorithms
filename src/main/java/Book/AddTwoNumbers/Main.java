package Book.AddTwoNumbers;

import java.util.*;

// Chapter 99: Add Two Numbers
// You are given two linked lists representing two non-negative numbers. The digits are stored in
// reverse order and each of their nodes contain a single digit. Add the two numbers and return it
// as a
// linked list.
// Example result: "7 -> 0 -> 8".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.addTwoNumbers(list(2, 4, 3), list(5, 6, 4)));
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
