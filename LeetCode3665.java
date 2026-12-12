class Solution {
    public int uniquePaths(int[][] grid) {
        final int MOD = 1_000_000_007;
        int m = grid.length, n = grid[0].length;
        long[][][] dp = new long[m][n][2];
        dp[0][0][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;
                if (j > 0) {
                    long[] left = dp[i][j - 1];
                    dp[i][j][0] = grid[i][j - 1] == 1 ? left[1] : (left[0] + left[1]) % MOD;
                }
                if (i > 0) {
                    long[] up = dp[i - 1][j];
                    dp[i][j][1] = grid[i - 1][j] == 1 ? up[0] : (up[0] + up[1]) % MOD;
                }
            }
        }
        return (int) ((dp[m - 1][n - 1][0] + dp[m - 1][n - 1][1]) % MOD);
    }
}
