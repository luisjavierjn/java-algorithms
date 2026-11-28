package Book.MajorityElement;

import java.util.*;

// Book section 46.1 Java Solution 1 - Naive.
public class SortedCounter implements Strategy {
    @Override
    public int majorityElement(int[] num) {
        if (num.length == 1) {
            return num[0];
        }

        Arrays.sort(num);

        int prev = num[0];
        int count = 1;
        for (int i = 1; i < num.length; i++) {
            if (num[i] == prev) {
                count++;
                if (count > num.length / 2) return num[i];
            } else {
                count = 1;
                prev = num[i];
            }
        }

        return 0;
    }
}
