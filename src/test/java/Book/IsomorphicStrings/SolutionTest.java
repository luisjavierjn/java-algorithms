package Book.IsomorphicStrings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.Random;

class SolutionTest {
    private final JavaSolution sol = new JavaSolution();

    @Test
    void acceptsBijectionsAndCharactersMappedToThemselves() {
        assertTrue(sol.isIsomorphic("egg", "add"));
        assertTrue(sol.isIsomorphic("paper", "title"));
        assertTrue(sol.isIsomorphic("abc", "abc"));
    }

    @Test
    void rejectsInconsistentMappingsInEitherDirection() {
        assertFalse(sol.isIsomorphic("foo", "bar"));
        assertFalse(sol.isIsomorphic("ab", "aa"));
        assertFalse(sol.isIsomorphic("aa", "ab"));
    }

    @Test
    void handlesEmptyStringsAndDifferentLengths() {
        assertTrue(sol.isIsomorphic("", ""));
        assertFalse(sol.isIsomorphic("a", ""));
        assertFalse(sol.isIsomorphic("ab", "a"));
    }

    @Test
    void rejectsNullAccordingToTheExistingContract() {
        assertFalse(sol.isIsomorphic(null, "a"));
        assertFalse(sol.isIsomorphic("a", null));
        assertFalse(sol.isIsomorphic(null, null));
    }

    @Test
    void supportsUnicodeCharactersBeyondTheCharacterCache() {
        assertTrue(sol.isIsomorphic("\u0100\u0101\u0100", "\u0400\u0401\u0400"));
        assertFalse(sol.isIsomorphic("\u0100\u0101", "\u0400\u0400"));
    }

    @Test
    void matchesTheEqualityPatternOfEveryPairOfPositions() {
        Random random = new Random(3);
        for (int trial = 0; trial < 300; trial++) {
            int length = random.nextInt(12);
            StringBuilder first = new StringBuilder(), second = new StringBuilder();
            for (int i = 0; i < length; i++) {
                first.append((char) ('a' + random.nextInt(4)));
                second.append((char) ('x' + random.nextInt(4)));
            }
            boolean expected = true;
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < length; j++) {
                    if ((first.charAt(i) == first.charAt(j))
                            != (second.charAt(i) == second.charAt(j))) {
                        expected = false;
                    }
                }
            }
            assertEquals(expected, sol.isIsomorphic(first.toString(), second.toString()));
        }
    }
}
