package Book.ImplementStackUsingQueues;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        MyStack sol = new MyStack();
        assertEquals(true, sol.empty());
        sol.push(1);
        sol.push(2);
        assertEquals(2, sol.top());
        sol.pop();
        assertEquals(1, sol.top());
        sol.pop();
        assertEquals(true, sol.empty());
    }
}
