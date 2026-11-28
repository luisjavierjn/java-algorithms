package Book.TopKFrequentElements;

import java.util.*;

// Book section 75.1 Java Solution.
class ValueComparator implements Comparator<Integer> {
    HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

    public ValueComparator(HashMap<Integer, Integer> m) {
        map.putAll(m);
    }

    public int compare(Integer i1, Integer i2) {
        int diff = map.get(i2) - map.get(i1);

        if (diff == 0) {
            return Integer.compare(i1, i2);
        } else {
            return diff;
        }
    }
}
