class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int len = m + n - 1;
        if (len % 2 != 0 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;
        int max = len / 2;
        boolean[][] dp = new boolean[n][max + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean[] cur = new boolean[max + 1];
                int d = grid[i][j] == '(' ? 1 : -1;
                for (int b = 0; b <= max; b++) {
                    int prev = b - d;
                    if (prev < 0 || prev > max) continue;
                    if (i == 0 && j == 0) {
                        cur[b] = prev == 0;
                    } else {
                        cur[b] = (i > 0 && dp[j][prev]) || (j > 0 && dp[j - 1][prev]);
                    }
                }
                dp[j] = cur;
            }
        }
        return dp[n - 1][0];
    }
}
