package Book.IntegerBreak;

import java.util.*;

// Chapter 95: Integer Break
// Given a positive integer n, break it into the sum of at least two positive integers and maximize
// the
// product of those integers. Return the maximum product you can get.
// Example result: 36.
public class Main {
    static Strategy sol1 = new DynamicProgramming();
    static Strategy sol2 = new Regularities();

    public static void main(String[] args) {
        print(sol1.integerBreak(10));
        print(sol2.integerBreak(10));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
