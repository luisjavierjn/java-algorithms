package Book.LongestSubstringWithoutRepeatingCharacters;

import java.util.*;

// Chapter 36: Longest Substring Without Repeating
// Given a string, find the length of the longest substring without repeating characters. For
// example,
// the longest substring without repeating letters for "abcabcbb" is "abc", which the length is 3.
// For
// "bbbbb" the longest substring is "b", with the length of 1.
// Example result: 3.
public class Main {
    static Strategy sol1 = new FlagWindow();
    static Strategy sol2 = new RestartingHashMap();

    public static void main(String[] args) {
        print(sol1.lengthOfLongestSubstring("abcabcbb"));
        print(sol2.lengthOfLongestSubstring("abcabcbb"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
