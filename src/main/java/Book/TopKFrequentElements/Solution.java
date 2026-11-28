package Book.TopKFrequentElements;

import java.util.*;

// Book section 75.1 Java Solution.
public class Solution {
    public List<Integer> topKFrequent(int[] nums, int k) {
        List<Integer> result = new ArrayList<Integer>();

        HashMap<Integer, Integer> counter = new HashMap<Integer, Integer>();

        for (int i : nums) {
            if (counter.containsKey(i)) {
                counter.put(i, counter.get(i) + 1);
            } else {
                counter.put(i, 1);
            }
        }

        TreeMap<Integer, Integer> sortedMap =
                new TreeMap<Integer, Integer>(new ValueComparator(counter));
        sortedMap.putAll(counter);

        int i = 0;
        for (Map.Entry<Integer, Integer> entry : sortedMap.entrySet()) {
            result.add(entry.getKey());
            i++;
            if (i == k) break;
        }

        return result;
    }
}
