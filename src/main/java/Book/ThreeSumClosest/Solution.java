package Book.ThreeSumClosest;

import java.util.*;

// Book section 17.2 Java Solution.
public class Solution {
    public int threeSumClosest(int[] nums, int target) {
        long min = Long.MAX_VALUE;
        long result = 0;

        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            int j = i + 1;
            int k = nums.length - 1;
            while (j < k) {
                long sum = (long) nums[i] + nums[j] + nums[k];
                long diff = Math.abs(sum - target);

                if (diff == 0) return target;

                if (diff < min) {
                    min = diff;
                    result = sum;
                }
                if (sum <= target) {
                    j++;
                } else {
                    k--;
                }
            }
        }

        return Math.toIntExact(result);
    }
}
