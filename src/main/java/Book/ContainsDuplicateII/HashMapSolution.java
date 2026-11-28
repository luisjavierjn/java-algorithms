package Book.ContainsDuplicateII;

import java.util.*;

// Book section 32.2 Java Solution 2 - Simplified.
public class HashMapSolution implements Strategy {
    @Override
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int pre = map.get(nums[i]);
                if (i - pre <= k) return true;
            }
            map.put(nums[i], i);
        }

        return false;
    }
}
