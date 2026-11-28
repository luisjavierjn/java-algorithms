package Book.ValidPalindrome;

import java.util.*;

// Chapter 26: Valid Palindrome
// Given a string, determine if it is a palindrome, considering only alphanumeric characters and
// ignoring cases.
// Example result: true.
public class Main {
    static Strategy sol1 = new NaiveApproach();
    static Strategy sol2 = new UsingStack();
    static Strategy sol3 = new TwoPointers();

    public static void main(String[] args) {
        print(sol1.isPalindrome("Red rum, sir, is murder"));
        print(sol2.isPalindrome("Red rum, sir, is murder"));
        print(sol3.isPalindrome("Red rum, sir, is murder"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
