package Book.BasicCalculator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(23, sol.calculate("(1+(4+5+2)-3)+(6+8)"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(3, sol.calculate("1-( -2)"));
    }
}
