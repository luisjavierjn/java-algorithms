package Book.TopKFrequentElements;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        var actual = sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2);
        assertEquals(new HashSet<>(List.of(1, 2)), new HashSet<>(actual));
        assertEquals(List.of(1, 2).size(), actual.size());
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        var actual = sol.topKFrequent(new int[] {1, 2, 3}, 3);
        assertEquals(new HashSet<>(List.of(1, 2, 3)), new HashSet<>(actual));
        assertEquals(List.of(1, 2, 3).size(), actual.size());
    }
}
