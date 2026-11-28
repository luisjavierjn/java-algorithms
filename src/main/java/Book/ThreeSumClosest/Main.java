package Book.ThreeSumClosest;

import java.util.*;

// Chapter 17: 3Sum Closest
// Given an array S of n integers, find three integers in S such that the sum is closest to a given
// number, target. Return the sum of the three integers. You may assume that each input would have
// exactly one solution.
// Example result: 2.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.threeSumClosest(new int[] {-1, 2, 1, -4}, 1));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
