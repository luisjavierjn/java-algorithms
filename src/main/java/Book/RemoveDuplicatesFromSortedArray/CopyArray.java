package Book.RemoveDuplicatesFromSortedArray;

import java.util.*;

// Book section 34.3 Solution 2.
// Educational variant: allocates a result array; use InPlace for constant space.
public class CopyArray {
    // Create an array with all unique elements
    public static int[] removeDuplicates(int[] A) {
        if (A.length < 2) return A;

        int j = 0;
        int i = 1;

        while (i < A.length) {
            if (A[i] == A[j]) {
                i++;
            } else {
                j++;
                A[j] = A[i];
                i++;
            }
        }

        int[] B = Arrays.copyOf(A, j + 1);

        return B;
    }
}
