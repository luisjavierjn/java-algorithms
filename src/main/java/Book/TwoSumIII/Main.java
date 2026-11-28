package Book.TwoSumIII;

import java.util.*;

// Chapter 14: Two Sum III Data structure design
// Design and implement a TwoSum class. It should support the following operations: add and find.
public class Main {
    static TwoSum sol = new TwoSum();

    public static void main(String[] args) {
        sol.add(1);
        sol.add(3);
        sol.add(5);
        print(sol.find(4));
        print(sol.find(7));
        sol.add(3);
        print(sol.find(6));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
