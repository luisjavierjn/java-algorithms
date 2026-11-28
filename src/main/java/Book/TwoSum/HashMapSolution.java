package Book.TwoSum;

import java.util.*;

// Book section 12.2 Better Solution.
public class HashMapSolution implements Strategy {
    @Override
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Long, Integer> map = new HashMap<>();

        int[] result = new int[2];
        for (int i = 0; i < numbers.length; i++) {
            if (map.containsKey((long) numbers[i])) {
                int index = map.get((long) numbers[i]);
                result[0] = index + 1;
                result[1] = i + 1;
                break;
            } else {
                map.put((long) target - numbers[i], i);
            }
        }

        return result;
    }
}
