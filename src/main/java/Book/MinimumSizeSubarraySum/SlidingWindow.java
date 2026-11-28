package Book.MinimumSizeSubarraySum;

import java.util.*;

// Book section 23.2 Java Solution 1.
public class SlidingWindow implements Strategy {
    @Override
    public int minSubArrayLen(int s, int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int result = nums.length;

        int start = 0;
        long sum = 0;
        int i = 0;
        boolean exists = false;

        while (i <= nums.length) {
            if (sum >= s) {
                exists = true; // mark if there exists such a subarray
                if (start == i - 1) {
                    return 1;
                }

                result = Math.min(result, i - start);
                sum = sum - nums[start];
                start++;

            } else {
                if (i == nums.length) break;
                sum = sum + nums[i];
                i++;
            }
        }

        if (exists) return result;
        else return 0;
    }
}
