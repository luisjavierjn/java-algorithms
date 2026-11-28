package Book.GetTargetNumberUsingNumberList;

import java.util.*;

// Chapter 68: Get Target Number Using Number List
// Given a list of numbers and a target number, write a program to determine whether the target
// number
// can be calculated by applying "+-*/" operations to the number list? You can assume () is
// automatically added when necessary.
// Example result: true.
public class Main {
    static Solution sol = new Solution();

    public static void main(String[] args) {
        print(sol.isReachable(new ArrayList<>(List.of(1, 2, 3, 4)), 24));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
