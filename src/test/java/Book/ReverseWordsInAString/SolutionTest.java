package Book.ReverseWordsInAString;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("blue is sky the", sol.reverseWords("  the sky  is blue  "));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("", sol.reverseWords("  "));
    }
}
