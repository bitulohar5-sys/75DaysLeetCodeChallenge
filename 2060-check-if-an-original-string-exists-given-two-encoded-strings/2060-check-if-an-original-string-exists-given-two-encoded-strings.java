import java.util.*;

class Solution {

    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        // Difference can range from -1000 to 1000
        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = diff + 1000;

        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean result = false;

        // Process numbers in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        // Process numbers in s2
        if (!result && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // If s1 has unmatched wildcard characters
        if (!result && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            result = dfs(s1, s2, i, j + 1, diff - 1);
        }

        // If s2 has unmatched wildcard characters
        if (!result && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            result = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Match two actual characters
        if (!result && diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            result = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo[i][j][offset] = result;

        return result;
    }
}
