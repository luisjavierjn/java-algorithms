package Book.ImplementStackUsingArray;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        Stack<String> sol = new Stack<>(2);
        assertEquals(false, sol.isFull());
        assertEquals(true, sol.push("hello"));
        assertEquals(true, sol.push("world"));
        assertEquals(true, sol.isFull());
        assertEquals(false, sol.push("overflow"));
        assertEquals("world", sol.pop());
        assertEquals("hello", sol.pop());
        assertNull(sol.pop());
        assertEquals(false, sol.isFull());
    }
}
