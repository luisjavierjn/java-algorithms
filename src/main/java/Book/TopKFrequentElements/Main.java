package Book.TopKFrequentElements;

import java.util.*;

// Chapter 75: Top K Frequent Elements
// Given a non-empty array of integers, return the k most frequent elements.
// Example result: List.of(1,2).
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
