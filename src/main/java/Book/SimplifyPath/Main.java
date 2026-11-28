package Book.SimplifyPath;

import java.util.*;

// Chapter 52: Simplify Path
// Given an absolute path for a file (Unix-style), simplify it.
// Example result: "/c".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.simplifyPath("/a/./b/../../c/"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
