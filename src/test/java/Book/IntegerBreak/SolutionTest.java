package Book.IntegerBreak;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void dynamicProgrammingCase1() {
        Strategy sol = new DynamicProgramming();

        assertEquals(36, sol.integerBreak(10));
    }

    @Test
    void dynamicProgrammingCase2() {
        Strategy sol = new DynamicProgramming();

        assertEquals(1, sol.integerBreak(2));
    }

    @Test
    void regularitiesCase1() {
        Strategy sol = new Regularities();

        assertEquals(36, sol.integerBreak(10));
    }

    @Test
    void regularitiesCase2() {
        Strategy sol = new Regularities();

        assertEquals(1, sol.integerBreak(2));
    }
}
