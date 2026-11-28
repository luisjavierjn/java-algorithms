package Book.MajorityElement;

import java.util.*;

// Chapter 46: Majority Element
// Given an array of size n, find the majority element. The majority element is the element that
// appears more than ⌊ n/2 ⌋ times. (assume that the array is non-empty and the majority element
// always
// exist in the array.)
// Example result: 2.
public class Main {
    static Strategy sol1 = new SortedCounter();
    static Strategy sol2 = new Sorting();
    static Strategy sol3 = new MajorityVote();

    public static void main(String[] args) {
        print(sol1.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
        print(sol2.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
        print(sol3.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
