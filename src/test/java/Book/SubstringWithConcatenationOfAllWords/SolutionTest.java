package Book.SubstringWithConcatenationOfAllWords;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(
                List.of(0, 9),
                sol.findSubstring("barfoothefoobarman", new String[] {"foo", "bar"}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(
                List.of(8),
                sol.findSubstring(
                        "wordgoodgoodgoodbestword", new String[] {"word", "good", "best", "good"}));
    }
}
