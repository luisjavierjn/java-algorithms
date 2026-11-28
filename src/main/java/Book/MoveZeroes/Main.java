package Book.MoveZeroes;

import java.util.*;

// Chapter 72: Move Zeroes
// Given an array nums, write a function to move all 0’s to the end of it while maintaining the
// relative order of the non-zero elements.
// Example result: {1,3,12,0,0}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            int[] values = {0, 1, 0, 3, 12};
            sol.moveZeroes(values);
            print(values);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
