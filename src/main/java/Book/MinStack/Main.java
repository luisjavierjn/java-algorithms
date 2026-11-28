package Book.MinStack;

import java.util.*;

// Chapter 45: Min Stack
// Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
public class Main {
    static MinStack sol = new MinStack();

    public static void main(String[] args) {
        sol.push(-2);
        sol.push(0);
        sol.push(-3);
        print(sol.getMin());
        sol.pop();
        print(sol.top());
        print(sol.getMin());
        sol.push(-2);
        sol.pop();
        print(sol.getMin());
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
