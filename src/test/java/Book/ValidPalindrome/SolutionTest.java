package Book.ValidPalindrome;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void naiveApproachCase1() {
        Strategy sol = new NaiveApproach();

        assertEquals(true, sol.isPalindrome("Red rum, sir, is murder"));
    }

    @Test
    void naiveApproachCase2() {
        Strategy sol = new NaiveApproach();

        assertEquals(false, sol.isPalindrome("race a car"));
    }

    @Test
    void naiveApproachCase3() {
        Strategy sol = new NaiveApproach();

        assertEquals(true, sol.isPalindrome(""));
    }

    @Test
    void naiveApproachCase4() {
        Strategy sol = new NaiveApproach();

        assertEquals(true, sol.isPalindrome(".,"));
    }

    @Test
    void usingStackCase1() {
        Strategy sol = new UsingStack();

        assertEquals(true, sol.isPalindrome("Red rum, sir, is murder"));
    }

    @Test
    void usingStackCase2() {
        Strategy sol = new UsingStack();

        assertEquals(false, sol.isPalindrome("race a car"));
    }

    @Test
    void usingStackCase3() {
        Strategy sol = new UsingStack();

        assertEquals(true, sol.isPalindrome(""));
    }

    @Test
    void usingStackCase4() {
        Strategy sol = new UsingStack();

        assertEquals(true, sol.isPalindrome(".,"));
    }

    @Test
    void twoPointersCase1() {
        Strategy sol = new TwoPointers();

        assertEquals(true, sol.isPalindrome("Red rum, sir, is murder"));
    }

    @Test
    void twoPointersCase2() {
        Strategy sol = new TwoPointers();

        assertEquals(false, sol.isPalindrome("race a car"));
    }

    @Test
    void twoPointersCase3() {
        Strategy sol = new TwoPointers();

        assertEquals(true, sol.isPalindrome(""));
    }

    @Test
    void twoPointersCase4() {
        Strategy sol = new TwoPointers();

        assertEquals(true, sol.isPalindrome(".,"));
    }
}
