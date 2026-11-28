package Book.LengthOfLastWord;

import java.util.*;

// Chapter 29: Length of Last Word
// Given a string s consists of upper/lower-case alphabets and empty space characters ’ ’, return
// the
// length of last word in the string. If the last word does not exist, return 0.
// Example result: 5.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.lengthOfLastWord("Hello World"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
