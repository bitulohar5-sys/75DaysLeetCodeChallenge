import java.util.*;

class Solution {
    int m, n, total;
    Map<Integer, Integer> map;
    Random random;

    public Solution(int m, int n) {
        this.m = m;
        this.n = n;
        total = m * n;
        map = new HashMap<>();
        random = new Random();
    }

    public int[] flip() {
        int r = random.nextInt(total);
        total--;

        int x = map.getOrDefault(r, r);
        map.put(r, map.getOrDefault(total, total));

        return new int[]{x / n, x % n};
    }

    public void reset() {
        total = m * n;
        map.clear();
    }
}