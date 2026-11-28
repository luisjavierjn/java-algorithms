package Book.ImplementStrStr;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void naiveApproachCase1() {
        Strategy sol = new NaiveApproach();

        assertEquals(2, sol.strStr("hello", "ll"));
    }

    @Test
    void naiveApproachCase2() {
        Strategy sol = new NaiveApproach();

        assertEquals(-1, sol.strStr("aaaaa", "bba"));
    }

    @Test
    void naiveApproachCase3() {
        Strategy sol = new NaiveApproach();

        assertEquals(0, sol.strStr("", ""));
    }

    @Test
    void kMPCase1() {
        Strategy sol = new KMP();

        assertEquals(2, sol.strStr("hello", "ll"));
    }

    @Test
    void kMPCase2() {
        Strategy sol = new KMP();

        assertEquals(-1, sol.strStr("aaaaa", "bba"));
    }

    @Test
    void kMPCase3() {
        Strategy sol = new KMP();

        assertEquals(0, sol.strStr("", ""));
    }
}
