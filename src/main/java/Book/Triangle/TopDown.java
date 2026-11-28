package Book.Triangle;

import java.util.*;

// Book section 30.1 Top-Down Approach (corrected).
public class TopDown implements Strategy {
    // Corrects section 30.1 by reading parents before overwriting them.
    // O(rows^2) time and O(rows) extra space.
    @Override
    public int minimumTotal(ArrayList<ArrayList<Integer>> triangle) {
        if (triangle.isEmpty()) return 0;
        int[] sums = new int[triangle.size()];
        sums[0] = triangle.get(0).get(0);
        for (int row = 1; row < triangle.size(); row++) {
            for (int col = row; col >= 0; col--) {
                int parent;
                if (col == row) parent = sums[col - 1];
                else if (col == 0) parent = sums[col];
                else parent = Math.min(sums[col - 1], sums[col]);
                sums[col] = parent + triangle.get(row).get(col);
            }
        }
        return Arrays.stream(sums).min().orElse(0);
    }
}
