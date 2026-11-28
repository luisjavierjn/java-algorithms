package Book.MedianOfTwoSortedArrays;

import java.util.*;

// Book section 6.2 Java Solution 2 (implemented from explanation).
public class MedianComparison implements Strategy {
    // Developed from the prose in section 6.2, whose halving rule assumes equal sizes.
    // For unequal sizes use section 6.1. O(log(n+m)) time and stack space.
    @Override
    public double findMedianSortedArrays(int[] A, int[] B) {
        if (A.length != B.length) return new KthElement().findMedianSortedArrays(A, B);
        if (A.length == 0)
            throw new IllegalArgumentException("At least one array must be nonempty");
        return median(A, 0, B, 0, A.length);
    }

    private double median(int[] A, int a, int[] B, int b, int size) {
        if (size == 1) return ((double) A[a] + B[b]) / 2;
        if (size == 2) return ((double) Math.max(A[a], B[b]) + Math.min(A[a + 1], B[b + 1])) / 2;
        double first = middle(A, a, size), second = middle(B, b, size);
        if (first == second) return first;
        int discard = (size - 1) / 2;
        if (first < second) return median(A, a + discard, B, b, size - discard);
        return median(A, a, B, b + discard, size - discard);
    }

    private double middle(int[] values, int start, int size) {
        int mid = start + size / 2;
        return size % 2 == 1 ? values[mid] : ((double) values[mid - 1] + values[mid]) / 2;
    }
}
