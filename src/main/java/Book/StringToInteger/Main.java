package Book.StringToInteger;

import java.util.*;

// Chapter 18: String to Integer (atoi)
// Hint: Carefully consider all possible input cases. If you want a challenge, please do not see
// below
// and ask yourself what are the possible input cases.
// Example result: -42.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.atoi("  -42"));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
