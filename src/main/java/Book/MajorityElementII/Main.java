package Book.MajorityElementII;

import java.util.*;

// Chapter 47: Majority Element II
// Given an integer array of size n, find all elements that appear more than ⌊ n/3 ⌋ times. The
// algorithm should run in linear time and in O(1) space.
// Example result: List.of(3).
public class Main {
    static Strategy sol1 = new Counter();
    static Strategy sol2 = new MajorityVote();

    public static void main(String[] args) {
        print(sol1.majorityElement(new int[] {3, 2, 3}));
        print(sol2.majorityElement(new int[] {3, 2, 3}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
