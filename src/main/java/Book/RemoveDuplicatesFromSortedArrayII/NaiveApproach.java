package Book.RemoveDuplicatesFromSortedArrayII;

import java.util.*;

// Book section 35.1 Naive Approach (corrected).
public class NaiveApproach implements Strategy {
    // Section 35.1 needs to compact retained values, not merely count removals.
    // O(n) time and O(1) extra space.
    @Override
    public int removeDuplicates(int[] A) {
        if (A.length == 0) return 0;
        int previous = A[0];
        boolean repeated = false;
        int write = 1;
        for (int read = 1; read < A.length; read++) {
            int value = A[read];
            if (value != previous) {
                previous = value;
                repeated = false;
            } else if (repeated) {
                continue;
            } else {
                repeated = true;
            }
            A[write++] = value;
        }
        return write;
    }
}
