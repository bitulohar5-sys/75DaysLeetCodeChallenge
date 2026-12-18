import java.util.*;

class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        // dpPrev[i] = minimum cost for first i elements
        // using exactly j-1 subarrays.
        long[] dpPrev = new long[n + 1];
        Arrays.fill(dpPrev, INF);
        dpPrev[0] = 0;

        long answer = INF;

        for (int j = 1; j <= n; j++) {

            long[] dpCur = new long[n + 1];
            Arrays.fill(dpCur, INF);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];

            int head = 0, tail = -1;

            for (int i = j; i <= n; i++) {

                int p = i - 1;

                // Add line:
                // y = -prefCost[p] * x + dpPrev[p]

                if (dpPrev[p] != INF) {

                    long nm = -prefCost[p];
                    long nb = dpPrev[p];

                    while (tail - head >= 1 &&
                           bad(m[tail - 1], b[tail - 1],
                               m[tail], b[tail],
                               nm, nb)) {
                        tail--;
                    }

                    m[++tail] = nm;
                    b[tail] = nb;
                }

                long x = prefNum[i] + (long) k * j;

                // Query minimum line value
                while (head < tail &&
                       m[head + 1] * x + b[head + 1]
                       <= m[head] * x + b[head]) {
                    head++;
                }

                long best = m[head] * x + b[head];

                dpCur[i] = x * prefCost[i] + best;
            }

            dpPrev = dpCur;
            answer = Math.min(answer, dpPrev[n]);
        }

        return answer;
    }

    // Check whether the middle line is unnecessary.
    private boolean bad(long m1, long b1,
                        long m2, long b2,
                        long m3, long b3) {

        return (b2 - b1) * (m2 - m3)
             >= (b3 - b2) * (m1 - m2);
    }
}
