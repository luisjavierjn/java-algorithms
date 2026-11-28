package Book.RangeSumQuery2DImmutable;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SolutionTest {
    @Test
    void operations() {
        NumMatrix sol =
                new NumMatrix(
                        new int[][] {
                            {3, 0, 1, 4, 2},
                            {5, 6, 3, 2, 1},
                            {1, 2, 0, 1, 5},
                            {4, 1, 0, 1, 7},
                            {1, 0, 3, 0, 5}
                        });
        assertEquals(8, sol.sumRegion(2, 1, 4, 3));
        assertEquals(11, sol.sumRegion(1, 1, 2, 2));
        assertEquals(12, sol.sumRegion(1, 2, 2, 4));
    }
}
