package Book.WordPattern;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(true, sol.wordPattern("abba", "dog cat cat dog"));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(false, sol.wordPattern("abba", "dog cat cat fish"));
    }
}
