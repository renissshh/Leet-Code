class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= 1 << edge[0];
        }
        int full = 1 << n;
        int[] dp = new int[full];
        for (int mask = 1; mask < full; mask++) {
            dp[mask] = -1;
        }
        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == -1) continue;
            int position = Integer.bitCount(mask) + 1;
            for (int node = 0; node < n; node++) {
                int bit = 1 << node;
                if ((mask & bit) != 0) continue;
                if ((mask & prereq[node]) != prereq[node]) continue;
                dp[mask | bit] = Math.max(dp[mask | bit], dp[mask] + position * score[node]);
            }
        }
        return dp[full - 1];
    }
}
