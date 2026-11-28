package Book.SpiralMatrix;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void iterativeCase1() {
        Strategy sol = new Iterative();

        assertEquals(
                List.of(1, 2, 3, 6, 9, 8, 7, 4, 5),
                sol.spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }

    @Test
    void iterativeCase2() {
        Strategy sol = new Iterative();

        assertEquals(List.of(1, 2, 3), sol.spiralOrder(new int[][] {{1, 2, 3}}));
    }

    @Test
    void recursiveCase1() {
        Strategy sol = new Recursive();

        assertEquals(
                List.of(1, 2, 3, 6, 9, 8, 7, 4, 5),
                sol.spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }

    @Test
    void recursiveCase2() {
        Strategy sol = new Recursive();

        assertEquals(List.of(1, 2, 3), sol.spiralOrder(new int[][] {{1, 2, 3}}));
    }
}
