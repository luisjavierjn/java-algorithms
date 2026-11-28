package Book.TwoSumII;

import java.util.*;

// Chapter 13: Two Sum II Input array is sorted
// To solve this problem, we can use two points to scan the array from both sides. See Java solution
// below:
// Example result: {1,2}.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
