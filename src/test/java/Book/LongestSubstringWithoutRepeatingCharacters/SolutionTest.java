package Book.LongestSubstringWithoutRepeatingCharacters;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void flagWindowCase1() {
        Strategy sol = new FlagWindow();

        assertEquals(3, sol.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    void flagWindowCase2() {
        Strategy sol = new FlagWindow();

        assertEquals(1, sol.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    void flagWindowCase3() {
        Strategy sol = new FlagWindow();

        assertEquals(0, sol.lengthOfLongestSubstring(""));
    }

    @Test
    void flagWindowCase4() {
        Strategy sol = new FlagWindow();

        assertEquals(2, sol.lengthOfLongestSubstring("ĀbĀ"));
    }

    @Test
    void restartingHashMapCase1() {
        Strategy sol = new RestartingHashMap();

        assertEquals(3, sol.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    void restartingHashMapCase2() {
        Strategy sol = new RestartingHashMap();

        assertEquals(1, sol.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    void restartingHashMapCase3() {
        Strategy sol = new RestartingHashMap();

        assertEquals(0, sol.lengthOfLongestSubstring(""));
    }

    @Test
    void restartingHashMapCase4() {
        Strategy sol = new RestartingHashMap();

        assertEquals(2, sol.lengthOfLongestSubstring("ĀbĀ"));
    }
}
