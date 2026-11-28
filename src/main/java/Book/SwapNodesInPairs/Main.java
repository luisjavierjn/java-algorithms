package Book.SwapNodesInPairs;

import java.util.*;

// Chapter 111: Swap Nodes in Pairs
// Given a linked list, swap every two adjacent nodes and return its head.
// Example result: "2 -> 1 -> 4 -> 3".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.swapPairs(list(1, 2, 3, 4)));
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
