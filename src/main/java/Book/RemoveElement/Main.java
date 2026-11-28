package Book.RemoveElement;

import java.util.*;

// Chapter 48: Remove Element
// Given an array and a value, remove all instances of that value in place and return the new
// length.
// (Note: The order of elements can be changed. It doesn’t matter what you leave beyond the new
// length.)
// Example result: {2,2}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        {
            int[] values = {3, 2, 2, 3};
            int length = sol.removeElement(values, 3);
            print(Arrays.copyOf(values, length));
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
