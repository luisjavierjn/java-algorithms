package Book.MaximalRectangle;

import java.util.*;

// Chapter 91: Maximal Rectangle
// Given a 2D binary matrix filled with 0’s and 1’s, find the largest rectangle containing all ones
// and
// return its area.
// Example result: 6.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.maximalRectangle(
                            new char[][] {
                                "10100".toCharArray(),
                                "10111".toCharArray(),
                                "11111".toCharArray(),
                                "10010".toCharArray()
                            }));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
