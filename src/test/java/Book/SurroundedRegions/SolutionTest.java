package Book.SurroundedRegions;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void depthFirstSearchCase1() {
        Strategy sol = new DepthFirstSearch();
        char[][] board = {
            "XXXX".toCharArray(), "XOOX".toCharArray(), "XXOX".toCharArray(), "XOXX".toCharArray()
        };
        sol.solve(board);
        assertTrue(
                Arrays.deepEquals(
                        new char[][] {
                            "XXXX".toCharArray(),
                            "XXXX".toCharArray(),
                            "XXXX".toCharArray(),
                            "XOXX".toCharArray()
                        },
                        board));
    }

    @Test
    void depthFirstSearchCase2() {
        Strategy sol = new DepthFirstSearch();
        char[][] board = {{'O'}};
        sol.solve(board);
        assertTrue(Arrays.deepEquals(new char[][] {{'O'}}, board));
    }

    @Test
    void breadthFirstSearchCase1() {
        Strategy sol = new BreadthFirstSearch();
        char[][] board = {
            "XXXX".toCharArray(), "XOOX".toCharArray(), "XXOX".toCharArray(), "XOXX".toCharArray()
        };
        sol.solve(board);
        assertTrue(
                Arrays.deepEquals(
                        new char[][] {
                            "XXXX".toCharArray(),
                            "XXXX".toCharArray(),
                            "XXXX".toCharArray(),
                            "XOXX".toCharArray()
                        },
                        board));
    }

    @Test
    void breadthFirstSearchCase2() {
        Strategy sol = new BreadthFirstSearch();
        char[][] board = {{'O'}};
        sol.solve(board);
        assertTrue(Arrays.deepEquals(new char[][] {{'O'}}, board));
    }
}
