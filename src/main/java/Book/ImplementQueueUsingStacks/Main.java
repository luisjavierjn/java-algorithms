package Book.ImplementQueueUsingStacks;

import java.util.*;

// Chapter 116: Implement Queue using Stacks
// Implement the following operations of a queue using stacks.
public class Main {
    static MyQueue sol = new MyQueue();

    public static void main(String[] args) {
        print(sol.empty());
        sol.push(1);
        sol.push(2);
        print(sol.peek());
        sol.pop();
        sol.push(3);
        print(sol.peek());
        sol.pop();
        print(sol.peek());
        sol.pop();
        print(sol.empty());
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
