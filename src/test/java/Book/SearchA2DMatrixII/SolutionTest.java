package Book.SearchA2DMatrixII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void divideAndConquerCase1() {
        Strategy sol = new DivideAndConquer();

        assertEquals(true, sol.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
    }

    @Test
    void divideAndConquerCase2() {
        Strategy sol = new DivideAndConquer();

        assertEquals(false, sol.searchMatrix(new int[][] {{1}}, 0));
    }

    @Test
    void divideAndConquerCase3() {
        Strategy sol = new DivideAndConquer();

        assertEquals(true, sol.searchMatrix(new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}}, 6));
    }

    @Test
    void staircaseCase1() {
        Strategy sol = new Staircase();

        assertEquals(true, sol.searchMatrix(new int[][] {{1, 3, 5}, {7, 9, 11}}, 9));
    }

    @Test
    void staircaseCase2() {
        Strategy sol = new Staircase();

        assertEquals(false, sol.searchMatrix(new int[][] {{1}}, 0));
    }

    @Test
    void staircaseCase3() {
        Strategy sol = new Staircase();

        assertEquals(true, sol.searchMatrix(new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}}, 6));
    }
}
