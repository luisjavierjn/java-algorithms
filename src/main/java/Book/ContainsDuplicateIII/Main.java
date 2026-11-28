package Book.ContainsDuplicateIII;

import java.util.*;

// Chapter 33: Contains Duplicate III
// Given an array of integers, find out whether there are two distinct indices i and j in the array
// such that the difference between nums[i] and nums[j] is at most t and the difference between i
// and j
// is at most k.
// Example result: true.
public class Main {
    static Strategy sol1 = new OrderedSet();
    static Strategy sol2 = new SortedSubset();

    public static void main(String[] args) {
        print(sol1.containsNearbyAlmostDuplicate(new int[] {1, 2, 3, 1}, 3, 0));
        print(sol2.containsNearbyAlmostDuplicate(new int[] {1, 2, 3, 1}, 3, 0));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
