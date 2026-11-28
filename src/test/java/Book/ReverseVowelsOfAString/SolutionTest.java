package Book.ReverseVowelsOfAString;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals("holle", sol.reverseVowels("hello"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("Aa", sol.reverseVowels("aA"));
    }
}
