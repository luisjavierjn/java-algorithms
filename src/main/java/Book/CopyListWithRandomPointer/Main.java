package Book.CopyListWithRandomPointer;

import java.util.*;

// Chapter 102: Copy List with Random Pointer
// A linked list is given such that each node contains an additional random pointer which could
// point
// to any node in the list or null.
public class Main {
    static Strategy sol1 = new Interleaving();
    static Strategy sol2 = new HashMapSolution();

    public static void main(String[] args) {
        {
            RandomListNode head = new RandomListNode(1);
            head.next = new RandomListNode(2);
            head.random = head.next;
            head.next.random = head;
            RandomListNode copy = sol1.copyRandomList(head);
            print(
                    copy.label
                            + " -> "
                            + copy.next.label
                            + "; random: "
                            + copy.random.label
                            + ", "
                            + copy.next.random.label);
        }
        {
            RandomListNode head = new RandomListNode(1);
            head.next = new RandomListNode(2);
            head.random = head.next;
            head.next.random = head;
            RandomListNode copy = sol2.copyRandomList(head);
            print(
                    copy.label
                            + " -> "
                            + copy.next.label
                            + "; random: "
                            + copy.random.label
                            + ", "
                            + copy.next.random.label);
        }
    }

    private static void print(Object value) {
        if (value instanceof int[] array) System.out.println(Arrays.toString(array));
        else if (value instanceof Object[] array) System.out.println(Arrays.deepToString(array));
        else System.out.println(value);
    }
}
