package Book.RegularExpressionMatching;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void recursiveCase1() {
        Strategy sol = new Recursive();

        assertEquals(true, sol.isMatch("aab", "c*a*b"));
    }

    @Test
    void recursiveCase2() {
        Strategy sol = new Recursive();

        assertEquals(false, sol.isMatch("mississippi", "mis*is*p*."));
    }

    @Test
    void recursiveCase3() {
        Strategy sol = new Recursive();

        assertEquals(true, sol.isMatch("", "a*"));
    }

    @Test
    void readableRecursiveCase1() {
        Strategy sol = new ReadableRecursive();

        assertEquals(true, sol.isMatch("aab", "c*a*b"));
    }

    @Test
    void readableRecursiveCase2() {
        Strategy sol = new ReadableRecursive();

        assertEquals(false, sol.isMatch("mississippi", "mis*is*p*."));
    }

    @Test
    void readableRecursiveCase3() {
        Strategy sol = new ReadableRecursive();

        assertEquals(true, sol.isMatch("", "a*"));
    }
}
