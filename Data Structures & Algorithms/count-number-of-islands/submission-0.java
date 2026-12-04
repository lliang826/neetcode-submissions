class Solution {
    boolean[][] seen;
    int m;
    int n;
    int[][] directions = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int numIslands(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        int count = 0;
        seen = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !seen[i][j]) {
                    count++;
                    dfs(i, j, grid);
                }
            }
        }

        return count;
    }

    private void dfs(int row, int col, char[][] grid) {
        seen[row][col] = true;
        for (int[] d : directions) {
            int newRow = row + d[0];
            int newCol = col + d[1];
            if (isValid(newRow, newCol) && !seen[newRow][newCol] && grid[newRow][newCol] == '1') {
                dfs(newRow, newCol, grid);
            }
        }
    }

    private boolean isValid(int row, int col) {
        return row >= 0 && row < m && col >= 0 && col < n;
    }
}
