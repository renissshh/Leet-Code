class Solution {
    public int climbStairs(int n, int[] costs) {
        long[] dp = new long[n + 1];
        for (int j = 1; j <= n; j++) {
            long best = Long.MAX_VALUE;
            for (int d = 1; d <= 3 && j - d >= 0; d++) {
                best = Math.min(best, dp[j - d] + (long) d * d);
            }
            dp[j] = best + costs[j - 1];
        }
        return (int) dp[n];
    }
}
