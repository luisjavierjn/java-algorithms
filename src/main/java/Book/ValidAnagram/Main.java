package Book.ValidAnagram;

import java.util.*;

// Chapter 73: Valid Anagram
// Given two strings s and t, write a function to determine if t is an anagram of s.
// Example result: true.
public class Main {
    static Strategy sol1 = new ArrayCounting();
    static Strategy sol2 = new HashMapCounting();

    public static void main(String[] args) {
        print(sol1.isAnagram("anagram", "nagaram"));
        print(sol2.isAnagram("anagram", "nagaram"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
