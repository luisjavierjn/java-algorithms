package Book.LongestSubstringWithTwoDistinctCharacters;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void distinctLimits() {
        assertEquals(
                10, new TwoDistinct().lengthOfLongestSubstringTwoDistinct("abcbbbbcccbdddadacb"));
        assertEquals(3, new KDistinct().lengthOfLongestSubstringKDistinct("eceba", 2));
        assertEquals(0, new KDistinct().lengthOfLongestSubstringKDistinct("abc", 0));
        assertEquals(0, new TwoDistinct().lengthOfLongestSubstringTwoDistinct(""));
    }
}
