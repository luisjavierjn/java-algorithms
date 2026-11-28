package Book.ReverseWordsInAString;

import java.util.*;

// Chapter 40: Reverse Words in a String
// Given an input string, reverse the string word by word.
// Example result: "blue is sky the".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.reverseWords("  the sky  is blue  "));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
