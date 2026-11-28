package Book.ContainerWithMostWater;

import java.util.*;

// Chapter 57: Container With Most Water
// Container With Most Water
// Example result: 49.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
