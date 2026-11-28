package Book.ThreeSum;

import java.util.*;

// Chapter 15: 3Sum
// Given an array S of n integers, are there elements a, b, c in S such that a + b + c = 0? Find all
// unique triplets in the array which gives the sum of zero. Note: Elements in a triplet (a,b,c)
// must
// be in non-descending order. (ie, a ≤ b ≤ c) The solution set must not contain duplicate triplets.
// Example result: List.of(List.of(-1,-1,2),List.of(-1,0,1)).
public class Main {
    static Strategy sol1 = new NaiveApproach();
    static Strategy sol2 = new TwoPointers();

    public static void main(String[] args) {
        print(sol1.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
        print(sol2.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
