package Book.FlipGame;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(List.of("--++", "+--+", "++--"), sol.generatePossibleNextMoves("++++"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(List.of(), sol.generatePossibleNextMoves("+"));
    }
}
