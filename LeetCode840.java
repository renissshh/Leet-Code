class Solution {
    public int numMagicSquaresInside(int[][] grid) {
        int count = 0;
        for (int r = 0; r + 2 < grid.length; r++) {
            for (int c = 0; c + 2 < grid[0].length; c++) {
                if (isMagic(grid, r, c)) count++;
            }
        }
        return count;
    }

    private boolean isMagic(int[][] g, int r, int c) {
        if (g[r + 1][c + 1] != 5) return false;
        boolean[] seen = new boolean[10];
        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {
                int v = g[i][j];
                if (v < 1 || v > 9 || seen[v]) return false;
                seen[v] = true;
            }
        }
        for (int k = 0; k < 3; k++) {
            if (g[r + k][c] + g[r + k][c + 1] + g[r + k][c + 2] != 15) return false;
            if (g[r][c + k] + g[r + 1][c + k] + g[r + 2][c + k] != 15) return false;
        }
        return g[r][c] + g[r + 2][c + 2] == 10 && g[r][c + 2] + g[r + 2][c] == 10;
    }
}
