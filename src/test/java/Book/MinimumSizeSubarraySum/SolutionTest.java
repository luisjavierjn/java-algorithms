package Book.MinimumSizeSubarraySum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void slidingWindowCase1() {
        Strategy sol = new SlidingWindow();

        assertEquals(2, sol.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
    }

    @Test
    void slidingWindowCase2() {
        Strategy sol = new SlidingWindow();

        assertEquals(1, sol.minSubArrayLen(7, new int[] {7}));
    }

    @Test
    void slidingWindowCase3() {
        Strategy sol = new SlidingWindow();

        assertEquals(0, sol.minSubArrayLen(7, new int[] {1, 1}));
    }

    @Test
    void slidingWindowCase4() {
        Strategy sol = new SlidingWindow();

        assertEquals(2, sol.minSubArrayLen(2147483647, new int[] {2147483646, 2}));
    }

    @Test
    void deprecatedSlidingWindowCase1() {
        Strategy sol = new DeprecatedSlidingWindow();

        assertEquals(2, sol.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
    }

    @Test
    void deprecatedSlidingWindowCase2() {
        Strategy sol = new DeprecatedSlidingWindow();

        assertEquals(1, sol.minSubArrayLen(7, new int[] {7}));
    }

    @Test
    void deprecatedSlidingWindowCase3() {
        Strategy sol = new DeprecatedSlidingWindow();

        assertEquals(0, sol.minSubArrayLen(7, new int[] {1, 1}));
    }

    @Test
    void deprecatedSlidingWindowCase4() {
        Strategy sol = new DeprecatedSlidingWindow();

        assertEquals(2, sol.minSubArrayLen(2147483647, new int[] {2147483646, 2}));
    }
}
