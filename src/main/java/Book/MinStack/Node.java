package Book.MinStack;

import java.util.*;

// Book section 45.2 Java Solution.
class Node {
    int value;
    int min;
    Node next;

    Node(int x) {
        value = x;
        next = null;
        min = x;
    }
}
