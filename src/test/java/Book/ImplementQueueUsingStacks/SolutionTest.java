package Book.ImplementQueueUsingStacks;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        MyQueue sol = new MyQueue();
        assertEquals(true, sol.empty());
        sol.push(1);
        sol.push(2);
        assertEquals(1, sol.peek());
        sol.pop();
        sol.push(3);
        assertEquals(2, sol.peek());
        sol.pop();
        assertEquals(3, sol.peek());
        sol.pop();
        assertEquals(true, sol.empty());
    }
}
