class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preN = new long[n + 1];
        long[] preC = new long[n + 1];
        for (int i = 0; i < n; i++) {
            preN[i + 1] = preN[i] + nums[i];
            preC[i + 1] = preC[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        for (int l = n - 1; l >= 0; l--) {
            long best = Long.MAX_VALUE;
            long tail = (long) k * (preC[n] - preC[l]);
            for (int r = l; r < n; r++) {
                long seg = preN[r + 1] * (preC[r + 1] - preC[l]);
                best = Math.min(best, seg + tail + dp[r + 1]);
            }
            dp[l] = best;
        }
        return dp[0];
    }
}
