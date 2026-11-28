package Book.MinStack;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        MinStack sol = new MinStack();
        sol.push(-2);
        sol.push(0);
        sol.push(-3);
        assertEquals(-3, sol.getMin());
        sol.pop();
        assertEquals(0, sol.top());
        assertEquals(-2, sol.getMin());
        sol.push(-2);
        sol.pop();
        assertEquals(-2, sol.getMin());
    }
}
