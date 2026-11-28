package Book.CountAndSay;

import java.util.*;

// Chapter 60: Count and Say
// Count and Say
// Example result: "1211".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.countAndSay(4));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
