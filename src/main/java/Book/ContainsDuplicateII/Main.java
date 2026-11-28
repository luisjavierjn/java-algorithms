package Book.ContainsDuplicateII;

import java.util.*;

// Chapter 32: Contains Duplicate II
// Given an array of integers and an integer k, return true if and only if there are two distinct
// indices i and j in the array such that nums[i] = nums[j] and the difference between i and j is at
// most k.
// Example result: true.
public class Main {
    static Strategy sol1 = new MinimumGap();
    static Strategy sol2 = new HashMapSolution();

    public static void main(String[] args) {
        print(sol1.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
        print(sol2.containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
