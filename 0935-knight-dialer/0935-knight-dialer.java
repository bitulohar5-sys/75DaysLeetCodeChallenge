class Solution {
    public int knightDialer(int n) {
        int MOD = 1000000007;

        int[][] moves = {
            {4, 6},       // 0
            {6, 8},       // 1
            {7, 9},       // 2
            {4, 8},       // 3
            {0, 3, 9},    // 4
            {},           // 5
            {0, 1, 7},    // 6
            {2, 6},       // 7
            {1, 3},       // 8
            {2, 4}        // 9
        };

        long[] dp = new long[10];

        for (int i = 0; i < 10; i++) {
            dp[i] = 1;
        }

        for (int len = 2; len <= n; len++) {
            long[] next = new long[10];

            for (int digit = 0; digit < 10; digit++) {
                for (int move : moves[digit]) {
                    next[digit] = (next[digit] + dp[move]) % MOD;
                }
            }

            dp = next;
        }

        long result = 0;

        for (long count : dp) {
            result = (result + count) % MOD;
        }

        return (int) result;
    }
}
