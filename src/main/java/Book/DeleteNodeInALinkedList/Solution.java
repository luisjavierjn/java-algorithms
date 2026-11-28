package Book.DeleteNodeInALinkedList;

import java.util.*;

// Book section 119.1 Java Solution.
public class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
