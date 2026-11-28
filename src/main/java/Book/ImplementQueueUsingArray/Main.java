package Book.ImplementQueueUsingArray;

import java.util.*;

// Chapter 118: Implement a Queue using an Array
// Implement a fixed-capacity generic queue using a circular array.
public class Main {
    static Queue<Integer> sol = new Queue<>(Integer.class, 2);

    public static void main(String[] args) {
        print(sol.push(1));
        print(sol.push(2));
        print(sol.push(3));
        print(sol.peek());
        print(sol.pop());
        print(sol.push(3));
        print(sol.peek());
        print(sol.size());
        sol.pop();
        print(sol.peek());
        sol.pop();
        print(sol.peek());
        print(sol.pop());
        print(sol.push(4));
        print(sol.peek());
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
