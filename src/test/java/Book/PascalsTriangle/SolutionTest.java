package Book.PascalsTriangle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                List.of(
                        List.of(1),
                        List.of(1, 1),
                        List.of(1, 2, 1),
                        List.of(1, 3, 3, 1),
                        List.of(1, 4, 6, 4, 1)),
                sol.generate(5));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(List.of(), sol.generate(0));
    }
}
