package Book.ReverseVowelsOfAString;

import java.util.*;

// Chapter 69: Reverse Vowels of a String
// Write a function that takes a string as input and reverse only the vowels of a string.
// Example result: "holle".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.reverseVowels("hello"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
