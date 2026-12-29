
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Store prerequisites using bitmasks
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        // dp[mask] = maximum profit for selected nodes
        int[] dp = new int[total];

        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next position (1-based)
            int pos = Integer.bitCount(mask) + 1;

            // Find nodes not yet processed
            int remaining = (total - 1) ^ mask;

            while (remaining != 0) {

                // Extract the rightmost set bit
                int bit = remaining & -remaining;

                int i = Integer.numberOfTrailingZeros(bit);

                remaining ^= bit;

                // Check whether all prerequisites are completed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | bit;

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
