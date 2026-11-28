package Book.MergeIntervals;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        ArrayList<Interval> intervals =
                new ArrayList<>(
                        Arrays.asList(
                                new Interval(1, 3),
                                new Interval(2, 6),
                                new Interval(8, 10),
                                new Interval(15, 18)));
        assertEquals("[[1, 6], [8, 10], [15, 18]]", sol.merge(intervals).toString());
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals(0, sol.merge(new ArrayList<>()).size());
    }
}
