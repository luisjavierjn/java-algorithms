package Book.SummaryRanges;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        assertEquals(List.of("0->2", "4->5", "7"), sol.summaryRanges(new int[] {0, 1, 2, 4, 5, 7}));
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(
                List.of("-2147483648", "2147483647"),
                sol.summaryRanges(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }
}
