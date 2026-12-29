import java.util.*;

class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            add(board, i, 0, q);
            add(board, i, n - 1, q);
        }

        for (int j = 0; j < n; j++) {
            add(board, 0, j, q);
            add(board, m - 1, j, q);
        }

        int[][] dir = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];

            for (int[] d : dir) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nc >= 0 && nr < m && nc < n
                        && board[nr][nc] == 'O') {
                    board[nr][nc] = '#';
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                } else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    public void add(char[][] board, int r, int c, Queue<int[]> q) {
        if (board[r][c] == 'O') {
            board[r][c] = '#';
            q.offer(new int[]{r, c});
        }
    }
}