import java.util.*;

class Solution {
    public int numMatchingSubseq(String s, String[] words) {

        List<Integer>[] positions = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            positions[i] = new ArrayList<>();
        }

        // Store positions of each character in s
        for (int i = 0; i < s.length(); i++) {
            positions[s.charAt(i) - 'a'].add(i);
        }

        int count = 0;

        for (String word : words) {
            int prev = -1;
            boolean match = true;

            for (char ch : word.toCharArray()) {

                List<Integer> list = positions[ch - 'a'];

                int index = Collections.binarySearch(list, prev + 1);

                if (index < 0) {
                    index = -index - 1;
                }

                if (index == list.size()) {
                    match = false;
                    break;
                }

                prev = list.get(index);
            }

            if (match) {
                count++;
            }
        }

        return count;
    }
}
