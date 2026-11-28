package Book.RegularExpressionMatching;

import java.util.*;

// Chapter 9: Regular Expression Matching in Java
// Implement regular expression matching with support for ’.’ and ’*’.
// Example result: true.
public class Main {
    static Strategy sol1 = new Recursive();
    static Strategy sol2 = new ReadableRecursive();

    public static void main(String[] args) {
        print(sol1.isMatch("aab", "c*a*b"));
        print(sol2.isMatch("aab", "c*a*b"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
