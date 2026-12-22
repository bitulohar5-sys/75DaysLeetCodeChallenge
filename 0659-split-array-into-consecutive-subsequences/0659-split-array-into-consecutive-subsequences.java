import java.util.*;

class Solution {
    public boolean isPossible(int[] nums) {

        Map<Integer, Integer> freq = new HashMap<>();
        Map<Integer, Integer> need = new HashMap<>();

        // Count frequency of each number
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int num : nums) {

            if (freq.get(num) == 0) {
                continue;
            }

            // Extend an existing subsequence
            if (need.getOrDefault(num, 0) > 0) {

                need.put(num, need.get(num) - 1);
                need.put(num + 1,
                    need.getOrDefault(num + 1, 0) + 1);

            }
            // Start a new subsequence of length 3
            else if (freq.getOrDefault(num + 1, 0) > 0 &&
                     freq.getOrDefault(num + 2, 0) > 0) {

                freq.put(num + 1, freq.get(num + 1) - 1);
                freq.put(num + 2, freq.get(num + 2) - 1);

                need.put(num + 3,
                    need.getOrDefault(num + 3, 0) + 1);

            }
            else {
                return false;
            }

            freq.put(num, freq.get(num) - 1);
        }

        return true;
    }
}
