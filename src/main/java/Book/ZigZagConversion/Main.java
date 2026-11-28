package Book.ZigZagConversion;

import java.util.*;

// Chapter 27: ZigZag Conversion
// The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like this:
// (you
// may want to display this pattern in a fixed font for better legibility)
// Example result: "PAHNAPLSIIGYIR".
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.convert("PAYPALISHIRING", 3));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
