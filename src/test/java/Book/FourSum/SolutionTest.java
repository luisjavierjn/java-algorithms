package Book.FourSum;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void solutionCase1() {
        Solution sol = new Solution();

        var actual = sol.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0);
        assertEquals(
                new HashSet<>(
                        List.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1))),
                new HashSet<>(actual));
        assertEquals(
                List.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1)).size(),
                actual.size());
    }

    @Test
    void solutionCase2() {
        Solution sol = new Solution();

        var actual =
                sol.fourSum(new int[] {1000000000, 1000000000, 1000000000, 1000000000}, -294967296);
        assertEquals(new HashSet<>(List.of()), new HashSet<>(actual));
        assertEquals(List.of().size(), actual.size());
    }
}
