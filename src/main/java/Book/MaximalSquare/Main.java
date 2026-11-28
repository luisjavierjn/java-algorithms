package Book.MaximalSquare;

import java.util.*;

// Chapter 92: Maximal Square
// Given a 2D binary matrix filled with 0’s and 1’s, find the largest square containing all 1’s and
// return its area.
// Example result: 4.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            print(
                    sol.maximalSquare(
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
