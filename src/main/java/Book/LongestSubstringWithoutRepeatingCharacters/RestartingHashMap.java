package Book.LongestSubstringWithoutRepeatingCharacters;

import java.util.*;

// Book section 36.2 Java Solution 2.
public class RestartingHashMap implements Strategy {
    @Override
    public int lengthOfLongestSubstring(String s) {
        if (s == null) return 0;
        char[] arr = s.toCharArray();
        int pre = 0;

        HashMap<Character, Integer> map = new HashMap<Character, Integer>();

        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], i);
            } else {
                pre = Math.max(pre, map.size());
                i = map.get(arr[i]);
                map.clear();
            }
        }

        return Math.max(pre, map.size());
    }
}
