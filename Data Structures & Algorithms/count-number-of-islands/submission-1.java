class Solution {
    private boolean[][] seen;
    private char[][] grid;
    private int[][] neighbors = new int[][] {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

    public int numIslands(char[][] grid) {
        seen = new boolean[grid.length][grid[0].length];
        this.grid = grid;
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1' && !seen[i][j]) {
                    count++;
                    dfs(i, j);
                }
            }
        }

        return count;
    }

    private void dfs(int row, int col) {
        seen[row][col] = true;

        for (int[] neighbor : neighbors) {
            int newRow = row + neighbor[0];
            int newCol = col + neighbor[1];

            if (isValid(newRow, newCol) && !seen[newRow][newCol]) {
                dfs(newRow, newCol);
            }
        }
    }

    private boolean isValid(int row, int col) {
        return row >= 0 && row < grid.length && col >= 0 && col < grid[0].length && grid[row][col] == '1';
    }
}
