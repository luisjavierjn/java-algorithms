package Book.GasStation;

import java.util.*;

// Chapter 54: Gas Station
// There are N gas stations along a circular route, where the amount of gas at station i is gas[i].
// Example result: 3.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
