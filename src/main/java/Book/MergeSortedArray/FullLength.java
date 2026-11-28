package Book.MergeSortedArray;

import java.util.*;

// Book section 19.3 Java Solution 2.
public class FullLength implements Strategy {
    @Override
    public void merge(int A[], int m, int B[], int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (k >= 0) {
            if (j < 0 || (i >= 0 && A[i] > B[j])) A[k--] = A[i--];
            else A[k--] = B[j--];
        }
    }
}
