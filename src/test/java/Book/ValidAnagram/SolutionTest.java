package Book.ValidAnagram;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void arrayCountingCase1() {
        Strategy sol = new ArrayCounting();

        assertEquals(true, sol.isAnagram("anagram", "nagaram"));
    }

    @Test
    void arrayCountingCase2() {
        Strategy sol = new ArrayCounting();

        assertEquals(false, sol.isAnagram("rat", "car"));
    }

    @Test
    void hashMapCountingCase1() {
        Strategy sol = new HashMapCounting();

        assertEquals(true, sol.isAnagram("anagram", "nagaram"));
    }

    @Test
    void hashMapCountingCase2() {
        Strategy sol = new HashMapCounting();

        assertEquals(false, sol.isAnagram("rat", "car"));
    }
}
