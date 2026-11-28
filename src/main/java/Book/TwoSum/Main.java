package Book.TwoSum;

import java.util.*;

// Chapter 12: Two Sum
// Return the one-based indices of two numbers whose sum equals the target.
// Example result: {1,2}.
public class Main {
    static Strategy sol1 = new NaiveApproach();
    static Strategy sol2 = new HashMapSolution();

    public static void main(String[] args) {
        print(sol1.twoSum(new int[] {2, 7, 11, 15}, 9));
        print(sol2.twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
