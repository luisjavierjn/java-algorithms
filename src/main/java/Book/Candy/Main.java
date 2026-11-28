package Book.Candy;

import java.util.*;

// Chapter 58: Candy
// There are N children standing in a line. Each child is assigned a rating value. You are giving
// candies to these children subjected to the following requirements:
// Example result: 5.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.candy(new int[] {1, 0, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
