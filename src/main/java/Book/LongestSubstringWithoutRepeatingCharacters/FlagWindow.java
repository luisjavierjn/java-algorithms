package Book.LongestSubstringWithoutRepeatingCharacters;

import java.util.*;

// Book section 36.1 Java Solution 1.
public class FlagWindow implements Strategy {
    @Override
    public int lengthOfLongestSubstring(String s) {
        if (s == null) return 0;
        boolean[] flag = new boolean[Character.MAX_VALUE + 1];

        int result = 0;
        int start = 0;
        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            char current = arr[i];
            if (flag[current]) {
                result = Math.max(result, i - start);
                // the loop update the new start point
                // and reset flag array
                // for example, abccab, when it comes to 2nd c,
                // it update start from 0 to 3, reset flag for a,b
                for (int k = start; k < i; k++) {
                    if (arr[k] == current) {
                        start = k + 1;
                        break;
                    }
                    flag[arr[k]] = false;
                }
            } else {
                flag[current] = true;
            }
        }
        result = Math.max(arr.length - start, result);

        return result;
    }
}
