package Book.ContainsDuplicateIII;

import java.util.*;

// Book section 33.2 Java Solution 2.
public class SortedSubset implements Strategy {
    @Override
    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        if (k < 1 || t < 0) return false;

        SortedSet<Long> set = new TreeSet<Long>();

        for (int j = 0; j < nums.length; j++) {
            long leftBoundary = (long) nums[j] - t;
            long rightBoundary = (long) nums[j] + t + 1;
            SortedSet<Long> subSet = set.subSet(leftBoundary, rightBoundary);

            if (!subSet.isEmpty()) return true;

            set.add((long) nums[j]);

            if (j >= k) {
                set.remove((long) nums[j - k]);
            }
        }

        return false;
    }
}
