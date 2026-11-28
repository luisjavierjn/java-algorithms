package Book.MedianOfTwoSortedArrays;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

class SolutionTest {
    @Test
    void bothApproachesMatchMergedOrder() {
        Random random = new Random(6);
        for (int trial = 0; trial < 500; trial++) {
            int[] a = random.ints(random.nextInt(12), -20, 21).sorted().toArray();
            int[] b = random.ints(random.nextInt(12), -20, 21).sorted().toArray();
            if (a.length + b.length == 0) continue;
            int[] merged = new int[a.length + b.length];
            System.arraycopy(a, 0, merged, 0, a.length);
            System.arraycopy(b, 0, merged, a.length, b.length);
            Arrays.sort(merged);
            double expected =
                    ((double) merged[(merged.length - 1) / 2] + merged[merged.length / 2]) / 2;
            for (Strategy sol : new Strategy[] {new KthElement(), new MedianComparison()}) {
                assertEquals(expected, sol.findMedianSortedArrays(a, b), Arrays.toString(merged));
            }
        }
    }

    @Test
    void findsOddAndEvenMediansInTheBookStyleExamples() {
        for (Strategy sol : strategies()) {
            assertEquals(
                    5.0, sol.findMedianSortedArrays(new int[] {1, 4, 5}, new int[] {2, 5, 7, 8}));
            assertEquals(2.5, sol.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}));
        }
    }

    @Test
    void eitherArrayMayBeEmpty() {
        for (Strategy sol : strategies()) {
            assertEquals(2.0, sol.findMedianSortedArrays(new int[] {}, new int[] {1, 2, 3}));
            assertEquals(2.5, sol.findMedianSortedArrays(new int[] {1, 2, 3, 4}, new int[] {}));
        }
    }

    @Test
    void handlesRepeatedNegativeAndIdenticalValues() {
        for (Strategy sol : strategies()) {
            assertEquals(
                    -2.0,
                    sol.findMedianSortedArrays(new int[] {-5, -2, -2}, new int[] {-3, -2, 0}));
            assertEquals(7.0, sol.findMedianSortedArrays(new int[] {7, 7, 7}, new int[] {7, 7, 7}));
            assertEquals(-1.0, sol.findMedianSortedArrays(new int[] {-2}, new int[] {0}));
        }
    }

    @Test
    void averagingIntegerExtremesDoesNotOverflow() {
        for (Strategy sol : strategies()) {
            assertEquals(
                    (double) Integer.MAX_VALUE,
                    sol.findMedianSortedArrays(
                            new int[] {Integer.MAX_VALUE}, new int[] {Integer.MAX_VALUE}));
            assertEquals(
                    (double) Integer.MIN_VALUE,
                    sol.findMedianSortedArrays(
                            new int[] {Integer.MIN_VALUE}, new int[] {Integer.MIN_VALUE}));
            assertEquals(
                    -0.5,
                    sol.findMedianSortedArrays(
                            new int[] {Integer.MIN_VALUE}, new int[] {Integer.MAX_VALUE}));
        }
    }

    @Test
    void leavesBothInputArraysUnchanged() {
        for (Strategy sol : strategies()) {
            int[] a = {1, 4, 7}, b = {2, 3, 8};
            assertEquals(3.5, sol.findMedianSortedArrays(a, b));
            assertArrayEquals(new int[] {1, 4, 7}, a);
            assertArrayEquals(new int[] {2, 3, 8}, b);
        }
    }

    @Test
    void preservesTheOriginalStaticMedianAndKthElementApi() {
        assertEquals(2.0, Main.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}));
        assertEquals(
                -0.5,
                Main.findMedianSortedArrays(
                        new int[] {Integer.MIN_VALUE}, new int[] {Integer.MAX_VALUE}));
        int[] a = {-100, 1, 3, 7, 100}, b = {-100, 2, 4, 8, 100};
        int[] sortedSlice = {1, 2, 3, 4, 7, 8};
        for (int k = 0; k < sortedSlice.length; k++) {
            assertEquals(sortedSlice[k], Main.findKth(a, b, k, 1, 3, 1, 3));
        }
        assertEquals(4, Main.findKth(new int[] {}, b, 2, 0, -1, 0, 4));
        assertEquals(3, Main.findKth(a, new int[] {}, 2, 0, 4, 0, -1));
    }

    @Test
    void strategyEntryPointsRejectTwoEmptyArrays() {
        for (Strategy sol : strategies()) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> sol.findMedianSortedArrays(new int[] {}, new int[] {}));
        }
    }

    private Strategy[] strategies() {
        return new Strategy[] {new KthElement(), new MedianComparison()};
    }
}
