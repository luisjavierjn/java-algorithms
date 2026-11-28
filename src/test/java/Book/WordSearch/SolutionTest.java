package Book.WordSearch;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                true,
                sol.exist(
                        new char[][] {
                            "ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()
                        },
                        "ABCCED"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(
                false,
                sol.exist(
                        new char[][] {
                            "ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()
                        },
                        "ABCB"));
    }
}
