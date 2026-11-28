package Book.ImplementStackUsingQueues;

import java.util.*;

// Chapter 115: Implement Stack using Queues
// Implement the following operations of a stack using queues. push(x) – Push element x onto stack.
// pop() – Removes the element on top of the stack. top() – Get the top element. empty() – Return
// whether the stack is empty.
public class Main {
    static MyStack sol = new MyStack();

    public static void main(String[] args) {
        print(sol.empty());
        sol.push(1);
        sol.push(2);
        print(sol.top());
        sol.pop();
        print(sol.top());
        sol.pop();
        print(sol.empty());
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
