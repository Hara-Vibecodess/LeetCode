class Solution {
    boolean isClosed;

    public void dfs(int[][] grid, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n || grid[r][c] == 1) {
            return;
        }

        if (r == 0 || c == 0 || r == m - 1 || c == n - 1) {
            isClosed = false;
        }

        grid[r][c] = 1;

        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);
    }

    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    isClosed = true;
                    dfs(grid, i, j);

                    if (isClosed) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}