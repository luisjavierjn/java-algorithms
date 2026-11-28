package Book.MajorityElementII;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void counterCase1() {
        Strategy sol = new Counter();

        var actual = sol.majorityElement(new int[] {3, 2, 3});
        assertEquals(new HashSet<>(List.of(3)), new HashSet<>(actual));
        assertEquals(List.of(3).size(), actual.size());
    }

    @Test
    void counterCase2() {
        Strategy sol = new Counter();

        var actual = sol.majorityElement(new int[] {1});
        assertEquals(new HashSet<>(List.of(1)), new HashSet<>(actual));
        assertEquals(List.of(1).size(), actual.size());
    }

    @Test
    void counterCase3() {
        Strategy sol = new Counter();

        var actual = sol.majorityElement(new int[] {});
        assertEquals(new HashSet<>(List.of()), new HashSet<>(actual));
        assertEquals(List.of().size(), actual.size());
    }

    @Test
    void majorityVoteCase1() {
        Strategy sol = new MajorityVote();

        var actual = sol.majorityElement(new int[] {3, 2, 3});
        assertEquals(new HashSet<>(List.of(3)), new HashSet<>(actual));
        assertEquals(List.of(3).size(), actual.size());
    }

    @Test
    void majorityVoteCase2() {
        Strategy sol = new MajorityVote();

        var actual = sol.majorityElement(new int[] {1});
        assertEquals(new HashSet<>(List.of(1)), new HashSet<>(actual));
        assertEquals(List.of(1).size(), actual.size());
    }

    @Test
    void majorityVoteCase3() {
        Strategy sol = new MajorityVote();

        var actual = sol.majorityElement(new int[] {});
        assertEquals(new HashSet<>(List.of()), new HashSet<>(actual));
        assertEquals(List.of().size(), actual.size());
    }
}
