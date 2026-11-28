package Book.MajorityElement;

import java.util.*;

// Book section 46.2 Java Solution 2 - Much Simpler.
public class Sorting implements Strategy {
    @Override
    public int majorityElement(int[] num) {
        if (num.length == 1) {
            return num[0];
        }

        Arrays.sort(num);
        return num[num.length / 2];
    }
}
