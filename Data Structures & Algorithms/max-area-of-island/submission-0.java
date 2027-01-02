class Solution {
    boolean[][] visited;
    int[][] directions = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        visited = new boolean[m][n];
        int maxArea = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, dfs(0, i, j, m, n, grid));
                }
            }
        }

        return maxArea;
    }

    private int dfs(int area, int row, int col, int m, int n, int[][] grid) {
        visited[row][col] = true;
        area += 1;

        for (int[] d : directions) {
            int newRow = row + d[0];
            int newCol = col + d[1];
            if (isValid(newRow, newCol, m, n) && !visited[newRow][newCol] && grid[newRow][newCol] == 1) {
                area = Math.max(area, dfs(area, newRow, newCol, m, n, grid));
            }
        }

        return area;
    }

    private boolean isValid(int row, int col, int m, int n) {
        return row >= 0 && row < m && col >= 0 && col < n;
    }
}
