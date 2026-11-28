package Book.ValidSudoku;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                true,
                sol.isValidSudoku(
                        new char[][] {
                            "53..7....".toCharArray(),
                            "6..195...".toCharArray(),
                            ".98....6.".toCharArray(),
                            "8...6...3".toCharArray(),
                            "4..8.3..1".toCharArray(),
                            "7...2...6".toCharArray(),
                            ".6....28.".toCharArray(),
                            "...419..5".toCharArray(),
                            "....8..79".toCharArray()
                        }));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();
        char[][] board =
                new char[][] {
                    "53..7....".toCharArray(),
                    "6..195...".toCharArray(),
                    ".98....6.".toCharArray(),
                    "8...6...3".toCharArray(),
                    "4..8.3..1".toCharArray(),
                    "7...2...6".toCharArray(),
                    ".6....28.".toCharArray(),
                    "...419..5".toCharArray(),
                    "....8..79".toCharArray()
                };
        board[0][1] = '5';
        assertEquals(false, sol.isValidSudoku(board));
    }
}
