package Book.ImplementStackUsingArray;

import java.util.*;

// Chapter 98: Implement a Stack Using an Array in
// Implement a fixed-capacity generic stack using an array, with push and pop operations.
public class Main {
    static Stack<String> sol = new Stack<>(2);

    public static void main(String[] args) {
        print(sol.isFull());
        print(sol.push("hello"));
        print(sol.push("world"));
        print(sol.isFull());
        print(sol.push("overflow"));
        print(sol.pop());
        print(sol.pop());
        print(sol.pop());
        print(sol.isFull());
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
