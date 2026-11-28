package Book.FourSum;

import java.util.*;

// Chapter 16: 4Sum
// Given an array S of n integers, are there elements a, b, c, and d in S such that a + b + c + d =
// target? Find all unique quadruplets in the array which gives the sum of target.
// Example result: List.of(List.of(-2,-1,1,2),List.of(-2,0,0,2),List.of(-1,0,0,1)).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
