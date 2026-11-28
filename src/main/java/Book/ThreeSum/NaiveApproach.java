package Book.ThreeSum;

import java.util.*;

// Book section 15.1 Naive Solution (corrected).
public class NaiveApproach implements Strategy {
    // Corrects section 15.1: do not reuse and clear the same result list.
    // O(n^3) time; O(n) sorting space, excluding the result.
    @Override
    public ArrayList<ArrayList<Integer>> threeSum(int[] num) {
        Arrays.sort(num);
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < num.length - 2; i++) {
            if (i > 0 && num[i] == num[i - 1]) continue;
            for (int j = i + 1; j < num.length - 1; j++) {
                if (j > i + 1 && num[j] == num[j - 1]) continue;
                for (int k = j + 1; k < num.length; k++) {
                    if (k > j + 1 && num[k] == num[k - 1]) continue;
                    if ((long) num[i] + num[j] + num[k] == 0) {
                        result.add(new ArrayList<>(Arrays.asList(num[i], num[j], num[k])));
                    }
                }
            }
        }
        return result;
    }
}
