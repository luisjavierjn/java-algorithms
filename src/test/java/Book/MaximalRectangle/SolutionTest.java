package Book.MaximalRectangle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                6,
                sol.maximalRectangle(
                        new char[][] {
                            "10100".toCharArray(),
                            "10111".toCharArray(),
                            "11111".toCharArray(),
                            "10010".toCharArray()
                        }));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.maximalRectangle(new char[][] {}));
    }
}
