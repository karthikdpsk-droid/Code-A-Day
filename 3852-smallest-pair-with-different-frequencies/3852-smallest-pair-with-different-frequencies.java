import java.util.*;

class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        // Step 1: Count frequencies
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Sort unique values
        List<Integer> values = new ArrayList<>(freq.keySet());
        Collections.sort(values);

        // Step 3: Check pairs
        for (int i = 0; i < values.size(); i++) {
            for (int j = i + 1; j < values.size(); j++) {
                int x = values.get(i);
                int y = values.get(j);

                if (!freq.get(x).equals(freq.get(y))) {
                    return new int[]{x, y};
                }
            }
        }

        // Step 4: No valid pair
        return new int[]{-1, -1};
    }
}