package Book.LRUCache;

import java.util.*;

// Chapter 108: LRU Cache
// Design and implement a data structure for Least Recently Used (LRU) cache. It should support the
// following operations: get and set.
public class Main {
    static LRUCache sol = new LRUCache(2);

    public static void main(String[] args) {
        sol.set(1, 1);
        sol.set(2, 2);
        print(sol.get(1));
        sol.set(3, 3);
        print(sol.get(2));
        sol.set(1, 10);
        print(sol.get(1));
        sol.set(4, 4);
        print(sol.get(3));
        LRUCache empty = new LRUCache(0);
        empty.set(1, 1);
        print(empty.get(1));
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
