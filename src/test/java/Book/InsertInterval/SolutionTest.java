package Book.InsertInterval;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();
        ArrayList<Interval> intervals =
                new ArrayList<>(Arrays.asList(new Interval(1, 3), new Interval(6, 9)));
        assertEquals("[[1, 5], [6, 9]]", sol.insert(intervals, new Interval(2, 5)).toString());
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        assertEquals("[[1, 2]]", sol.insert(new ArrayList<>(), new Interval(1, 2)).toString());
    }
}
