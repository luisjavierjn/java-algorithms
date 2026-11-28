package Book.GroupAnagrams;

import java.util.*;

// Chapter 63: Group Anagrams
// Given an array of strings, return all groups of strings that are anagrams.
// Example result: List.of(List.of("eat","tea","ate"),List.of("tan","nat"),List.of("bat")).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
