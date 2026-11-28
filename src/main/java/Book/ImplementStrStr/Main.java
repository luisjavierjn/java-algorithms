package Book.ImplementStrStr;

import java.util.*;

// Chapter 22: Implement strStr()
// Implement strStr(). Returns the index of the first occurrence of needle in haystack, or -1 if
// needle
// is not part of haystack.
// Example result: 2.
public class Main {
    static Strategy sol1 = new NaiveApproach();
    static Strategy sol2 = new KMP();

    public static void main(String[] args) {
        print(sol1.strStr("hello", "ll"));
        print(sol2.strStr("hello", "ll"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
