package Book.RemoveDuplicatesFromSortedList;

import java.util.*;

// Book section 105.2 Solution 1.
public class Iterative implements Strategy {
    @Override
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode prev = head;
        ListNode p = head.next;

        while (p != null) {
            if (p.val == prev.val) {
                prev.next = p.next;
                p = p.next;

                // no change prev
            } else {
                prev = p;
                p = p.next;
            }
        }

        return head;
    }
}
