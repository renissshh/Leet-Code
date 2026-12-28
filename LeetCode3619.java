class Solution {
    public int countIslands(int[][] grid, int k) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] > 0 && islandSum(grid, i, j) % k == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private long islandSum(int[][] grid, int row, int col) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{row, col});
        long sum = grid[row][col];
        grid[row][col] = 0;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : directions) {
                int r = cell[0] + d[0];
                int c = cell[1] + d[1];
                if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) continue;
                sum += grid[r][c];
                grid[r][c] = 0;
                queue.add(new int[]{r, c});
            }
        }
        return sum;
    }
}
