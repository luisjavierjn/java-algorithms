package Book.ShortestPalindrome;

import java.util.*;

// Chapter 64: Shortest Palindrome
// Given a string S, you are allowed to convert it to a palindrome by adding characters in front of
// it.
// Find and return the shortest palindrome you can find by performing this transformation.
// Example result: "aaacecaaa".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.shortestPalindrome("aacecaaa"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
