package Book.PalindromeLinkedList;

import java.util.*;

// Chapter 117: Palindrome Linked List
// Given a singly linked list, determine if it is a palindrome.
// Example result: true.
public class Main {
    static Strategy sol1 = new ReversedCopy();
    static Strategy sol2 = new ReverseHalf();

    public static void main(String[] args) {
        print(sol1.isPalindrome(list(1, 2, 2, 1)));
        print(sol2.isPalindrome(list(1, 2, 2, 1)));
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
