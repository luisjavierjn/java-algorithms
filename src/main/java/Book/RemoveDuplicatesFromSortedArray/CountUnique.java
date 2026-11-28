package Book.RemoveDuplicatesFromSortedArray;

import java.util.*;

// Book section 34.4 Solution 3.
// Educational variant: counts unique values without compacting the input.
public class CountUnique {
    // Count the number of unique elements
    public static int countUnique(int[] A) {
        int count = 0;
        for (int i = 0; i < A.length - 1; i++) {
            if (A[i] == A[i + 1]) {

                count++;
            }
        }
        return (A.length - count);
    }
}
