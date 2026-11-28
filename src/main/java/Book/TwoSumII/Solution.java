package Book.TwoSumII;

import java.util.*;

public class Solution {
    public int[] twoSum(int[] numbers, int target) {
        if (numbers == null || numbers.length == 0) return null;

        int i = 0;
        int j = numbers.length - 1;

        while (i < j) {
            long x = (long) numbers[i] + numbers[j];
            if (x < target) {
                ++i;
            } else if (x > target) {
                j--;
            } else {
                return new int[] {i + 1, j + 1};
            }
        }

        return null;
    }
}
