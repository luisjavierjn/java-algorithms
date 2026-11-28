package Book.ContainsDuplicateIII;

import java.util.*;

// Book section 33.1 Java Solution 1.
public class OrderedSet implements Strategy {
    @Override
    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        if (k < 1 || t < 0) return false;

        TreeSet<Integer> set = new TreeSet<Integer>();

        for (int i = 0; i < nums.length; i++) {
            int c = nums[i];
            if ((set.floor(c) != null && (long) c <= (long) set.floor(c) + t)
                    || (set.ceiling(c) != null && (long) c >= (long) set.ceiling(c) - t))
                return true;

            set.add(c);

            if (i >= k) set.remove(nums[i - k]);
        }

        return false;
    }
}
