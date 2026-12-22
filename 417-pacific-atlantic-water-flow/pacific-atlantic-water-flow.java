class Solution {

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> ans = new ArrayList<>();

        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Pacific
        for (int i = 0; i < rows; i++) {
            dfs(heights, i, 0, pacific);
            dfs(heights, i, cols - 1, atlantic);
        }

        // Atlantic
        for (int j = 0; j < cols; j++) {
            dfs(heights, 0, j, pacific);
            dfs(heights, rows - 1, j, atlantic);
        }

        // Common cells
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (pacific[i][j] && atlantic[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }

    public void dfs(int[][] heights, int row, int col,
                    boolean[][] visited) {

        visited[row][col] = true;

        int rows = heights.length;
        int cols = heights[0].length;

        for (int k = 0; k < 4; k++) {

            int nr = row + dr[k];
            int nc = col + dc[k];

            if (nr >= 0 && nr < rows &&
                nc >= 0 && nc < cols &&
                !visited[nr][nc] &&
                heights[nr][nc] >= heights[row][col]) {

                dfs(heights, nr, nc, visited);
            }
        }
    }
}