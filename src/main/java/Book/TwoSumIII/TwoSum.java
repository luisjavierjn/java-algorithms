package Book.TwoSumIII;

import java.util.*;

// Book section 14.1 Java Solution.
public class TwoSum {
    private HashMap<Integer, Integer> elements = new HashMap<Integer, Integer>();

    public void add(int number) {
        if (elements.containsKey(number)) {
            elements.put(number, elements.get(number) + 1);
        } else {
            elements.put(number, 1);
        }
    }

    public boolean find(int value) {
        for (Integer i : elements.keySet()) {
            long difference = (long) value - i;
            if (difference < Integer.MIN_VALUE || difference > Integer.MAX_VALUE) continue;
            int target = (int) difference;
            if (elements.containsKey(target)) {
                if (i == target && elements.get(target) < 2) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }
}
