package Book.SubstringWithConcatenationOfAllWords;

import java.util.*;

// Chapter 38: Substring with Concatenation of All
// You are given a string, s, and a list of words, words, that are all of the same length. Find all
// starting indices of substring(s) in s that is a concatenation of each word in words exactly once
// and
// without any intervening characters.
// Example result: List.of(0,9).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.findSubstring("barfoothefoobarman", new String[] {"foo", "bar"}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
