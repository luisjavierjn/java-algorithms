package Book.MajorityElement;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void sortedCounterCase1() {
        Strategy sol = new SortedCounter();

        assertEquals(2, sol.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    void sortedCounterCase2() {
        Strategy sol = new SortedCounter();

        assertEquals(1, sol.majorityElement(new int[] {1}));
    }

    @Test
    void sortingCase1() {
        Strategy sol = new Sorting();

        assertEquals(2, sol.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    void sortingCase2() {
        Strategy sol = new Sorting();

        assertEquals(1, sol.majorityElement(new int[] {1}));
    }

    @Test
    void majorityVoteCase1() {
        Strategy sol = new MajorityVote();

        assertEquals(2, sol.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    void majorityVoteCase2() {
        Strategy sol = new MajorityVote();

        assertEquals(1, sol.majorityElement(new int[] {1}));
    }
}
