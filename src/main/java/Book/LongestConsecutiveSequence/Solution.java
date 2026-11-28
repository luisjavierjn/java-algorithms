package Book.LongestConsecutiveSequence;

import java.util.*;

// Book section 25.2 Java Solution.
public class Solution {
    // Hash-set expansion; O(n) expected time and O(n) space.
    public int longestConsecutive(int[] num) {
        Set<Integer> remaining = new HashSet<>();
        for (int value : num) remaining.add(value);
        int longest = 0;
        for (int value : num) {
            if (!remaining.remove(value)) continue;
            int length = 1;
            long left = (long) value - 1, right = (long) value + 1;
            while (left >= Integer.MIN_VALUE && remaining.remove((int) left)) {
                left--;
                length++;
            }
            while (right <= Integer.MAX_VALUE && remaining.remove((int) right)) {
                right++;
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }
}
