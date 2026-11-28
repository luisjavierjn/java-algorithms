package Book.KthLargestElementInAnArray;

import java.util.*;

// Book section 7.3 Java Solution 3 - Heap.
public class Heap implements Strategy {
    @Override
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<Integer>(k);
        for (int i : nums) {
            q.offer(i);

            if (q.size() > k) {
                q.poll();
            }
        }

        return q.peek();
    }
}
