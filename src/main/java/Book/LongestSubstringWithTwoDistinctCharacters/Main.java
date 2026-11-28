package Book.LongestSubstringWithTwoDistinctCharacters;

import java.util.*;

// Chapter 37: Longest Substring Which Contains 2
// Find the longest substring containing at most two distinct characters; also demonstrate k
// distinct characters.
public class Main {
    static TwoDistinct sol1 = new TwoDistinct();
    static KDistinct sol2 = new KDistinct();

    public static void main(String[] args) {
        print(sol1.lengthOfLongestSubstringTwoDistinct("abcbbbbcccbdddadacb"));
        print(sol2.lengthOfLongestSubstringKDistinct("eceba", 2));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
