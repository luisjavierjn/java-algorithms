package Book.RemoveDuplicatesFromSortedList;

import java.util.*;

// Book section 105.3 Solution 2.
public class TwoPointers implements Strategy {
    @Override
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode p = head;

        while (p != null && p.next != null) {
            if (p.val == p.next.val) {
                p.next = p.next.next;
            } else {
                p = p.next;
            }
        }

        return head;
    }
}
