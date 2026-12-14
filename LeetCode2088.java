class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean upward) {
        int m = grid.length, n = grid[0].length, total = 0;
        int[][] h = new int[m][n];
        for (int step = 0; step < m; step++) {
            int i = upward ? m - 1 - step : step;
            int below = upward ? i + 1 : i - 1;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) continue;
                if (below < 0 || below >= m || j == 0 || j == n - 1) {
                    h[i][j] = 1;
                } else {
                    h[i][j] = 1 + Math.min(h[below][j], Math.min(h[below][j - 1], h[below][j + 1]));
                }
                total += h[i][j] - 1;
            }
        }
        return total;
    }
}
