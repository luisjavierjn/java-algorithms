package Book.MedianOfTwoSortedArrays;

import java.util.*;

// Book section 6.1 Java Solution 1.
public class KthElement implements Strategy {
    @Override
    public double findMedianSortedArrays(int[] A, int[] B) {
        if (A.length + B.length == 0)
            throw new IllegalArgumentException("At least one array must be nonempty");
        return Main.findMedianSortedArrays(A, B);
    }
}
