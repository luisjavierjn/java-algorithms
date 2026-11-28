package Book.LRUCache;

import java.util.*;

// Book section 108.2 Java Solution.
class Node {
    int key;
    int value;
    Node pre;
    Node next;

    public Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}
