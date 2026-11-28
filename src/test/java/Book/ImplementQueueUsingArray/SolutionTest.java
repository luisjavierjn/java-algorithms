package Book.ImplementQueueUsingArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        Queue<Integer> sol = new Queue<>(Integer.class, 2);
        assertEquals(true, sol.push(1));
        assertEquals(true, sol.push(2));
        assertEquals(false, sol.push(3));
        assertEquals(Integer.valueOf(1), sol.peek());
        assertEquals(true, sol.pop());
        assertEquals(true, sol.push(3));
        assertEquals(Integer.valueOf(2), sol.peek());
        assertEquals(2, sol.size());
        sol.pop();
        assertEquals(Integer.valueOf(3), sol.peek());
        sol.pop();
        assertNull(sol.peek());
        assertEquals(false, sol.pop());
        assertEquals(true, sol.push(4));
        assertEquals(Integer.valueOf(4), sol.peek());
    }
}
