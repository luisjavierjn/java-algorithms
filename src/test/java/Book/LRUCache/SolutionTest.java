package Book.LRUCache;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        LRUCache sol = new LRUCache(2);
        sol.set(1, 1);
        sol.set(2, 2);
        assertEquals(1, sol.get(1));
        sol.set(3, 3);
        assertEquals(-1, sol.get(2));
        sol.set(1, 10);
        assertEquals(10, sol.get(1));
        sol.set(4, 4);
        assertEquals(-1, sol.get(3));
        LRUCache empty = new LRUCache(0);
        empty.set(1, 1);
        assertEquals(-1, empty.get(1));
    }
}
