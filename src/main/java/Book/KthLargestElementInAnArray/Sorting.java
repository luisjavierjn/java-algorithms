package Book.KthLargestElementInAnArray;

import java.util.*;

// Book section 7.1 Java Solution 1 - Sorting.
public class Sorting implements Strategy {
    @Override
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }
}
