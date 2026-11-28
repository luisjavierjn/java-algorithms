package Book.MajorityElement;

import java.util.*;

// Book section 46.3 Java Solution 3 - Linear Time Majority Vote Algorithm.
public class MajorityVote implements Strategy {
    @Override
    public int majorityElement(int[] nums) {
        int result = 0, count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                result = nums[i];
                count = 1;
            } else if (result == nums[i]) {
                count++;
            } else {
                count--;
            }
        }

        return result;
    }
}
