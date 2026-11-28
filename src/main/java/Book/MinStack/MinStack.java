package Book.MinStack;

import java.util.*;

// Book section 45.2 Java Solution.
public class MinStack {
    Node head;

    public void push(int x) {
        if (head == null) {
            head = new Node(x);
        } else {
            Node temp = new Node(x);
            temp.min = Math.min(head.min, x);
            temp.next = head;
            head = temp;
        }
    }

    public void pop() {
        if (head == null) return;
        head = head.next;
    }

    public int top() {
        if (head == null) return Integer.MAX_VALUE;

        return head.value;
    }

    public int getMin() {
        if (head == null) return Integer.MAX_VALUE;

        return head.min;
    }
}
