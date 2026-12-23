import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();

        backtrack(0, s, path, result);

        return result;
    }

    private void backtrack(int index, String s,
                           List<String> path,
                           List<List<String>> result) {

        // Base case: entire string is processed
        if (index == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        // Try every possible substring
        for (int i = index; i < s.length(); i++) {

            if (isPalindrome(s, index, i)) {

                path.add(s.substring(index, i + 1));

                backtrack(i + 1, s, path, result);

                // Backtracking
                path.remove(path.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
