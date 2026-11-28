package Book.CopyListWithRandomPointer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void copiesAndRestoresInterleaving() {
        Interleaving sol = new Interleaving();
        RandomListNode head = new RandomListNode(1);
        head.next = new RandomListNode(2);
        head.random = head.next;
        head.next.random = head;
        RandomListNode originalNext = head.next;
        RandomListNode copy = sol.copyRandomList(head);
        assertNotSame(head, copy);
        assertNotSame(originalNext, copy.next);
        assertEquals(1, copy.label);
        assertEquals(2, copy.next.label);
        assertSame(copy.next, copy.random);
        assertSame(copy, copy.next.random);
        assertSame(originalNext, head.next);
        assertSame(originalNext, head.random);
        copy.next.label = 99;
        assertEquals(2, originalNext.label);
        assertNull(sol.copyRandomList(null));
    }

    @Test
    void copiesAndRestoresHashMapSolution() {
        HashMapSolution sol = new HashMapSolution();
        RandomListNode head = new RandomListNode(1);
        head.next = new RandomListNode(2);
        head.random = head.next;
        head.next.random = head;
        RandomListNode originalNext = head.next;
        RandomListNode copy = sol.copyRandomList(head);
        assertNotSame(head, copy);
        assertNotSame(originalNext, copy.next);
        assertEquals(1, copy.label);
        assertEquals(2, copy.next.label);
        assertSame(copy.next, copy.random);
        assertSame(copy, copy.next.random);
        assertSame(originalNext, head.next);
        assertSame(originalNext, head.random);
        copy.next.label = 99;
        assertEquals(2, originalNext.label);
        assertNull(sol.copyRandomList(null));
    }
}
