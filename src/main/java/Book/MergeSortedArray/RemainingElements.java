package Book.MergeSortedArray;

import java.util.*;

// Book section 19.2 Java Solution 1.
public class RemainingElements implements Strategy {
    @Override
    public void merge(int A[], int m, int B[], int n) {

        while (m > 0 && n > 0) {
            if (A[m - 1] > B[n - 1]) {
                A[m + n - 1] = A[m - 1];
                m--;
            } else {
                A[m + n - 1] = B[n - 1];
                n--;
            }
        }

        while (n > 0) {
            A[m + n - 1] = B[n - 1];
            n--;
        }
    }
}
