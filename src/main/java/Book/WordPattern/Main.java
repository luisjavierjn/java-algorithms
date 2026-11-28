package Book.WordPattern;

import java.util.*;

// Chapter 77: Word Pattern
// Given a pattern and a string str, find if str follows the same pattern. Here follow means a full
// match, such that there is a bijection between a letter in pattern and a non-empty word in str.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.wordPattern("abba", "dog cat cat dog"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
