package Book.SearchForARange;

// Book section 61.2: binary search for both boundaries.
public class Solution {
    // Two logarithmic searches avoid the original linear scan through duplicates.
    // O(log n) time and O(1) extra space.
    public int[] searchRange(int[] nums, int target) {
        int[] range = {-1, -1};
        if (nums != null) binarySearch(nums, 0, nums.length - 1, target, range);
        return range;
    }

    public void binarySearch(int[] nums, int left, int right, int target, int[] range) {
        int low = left, high = right;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        if (low > right || nums[low] != target) return;
        range[0] = low;
        high = right;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] <= target) low = mid + 1;
            else high = mid - 1;
        }
        range[1] = high;
    }
}
