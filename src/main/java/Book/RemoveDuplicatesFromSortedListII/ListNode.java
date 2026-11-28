package Book.RemoveDuplicatesFromSortedListII;

import java.util.*;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        Set<ListNode> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ListNode node = this; node != null; node = node.next) {
            if (!seen.add(node)) {
                result.append(" -> (cycle)");
                break;
            }
            if (result.length() > 0) result.append(" -> ");
            result.append(node.val);
        }
        return result.toString();
    }
}
