package Book.FindMinimumInRotatedSortedArray;

import java.util.*;

// Book section 41.3 Java Solution 2 - Iteration.
public class Iterative implements Strategy {
    @Override
    public int findMin(int[] nums) {
        if (nums.length == 1) return nums[0];

        int left = 0;
        int right = nums.length - 1;

        // not rotated
        if (nums[left] < nums[right]) return nums[left];

        while (left <= right) {
            if (right - left == 1) {
                return nums[right];
            }

            int m = left + (right - left) / 2;

            if (nums[m] > nums[right]) left = m;
            else right = m;
        }

        return nums[left];
    }
}
