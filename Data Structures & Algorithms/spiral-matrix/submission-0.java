class Solution {
    private boolean[][] seen;
    Map<String, int[]> map = new HashMap<>();

    public List<Integer> spiralOrder(int[][] matrix) {
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("right");
        queue.offer("down");
        queue.offer("left");
        queue.offer("up");

        map.put("right", new int[] {0, 1});
        map.put("down", new int[] {1, 0});
        map.put("left", new int[] {0, -1});
        map.put("up", new int[] {-1, 0});

        int seenCount = 0;
        int m = matrix.length;
        int n = matrix[0].length;
        seen = new boolean[m][n];

        List<Integer> list = new ArrayList<>();
        String currentDirection = queue.poll();
        int[] currentPosition = new int[] {0, 0};

        while (seenCount < m * n) {
            int row = currentPosition[0];
            int col = currentPosition[1];
            list.add(matrix[row][col]);
            seen[row][col] = true;

            int[] newPosition = getNewRowAndNewCol(currentDirection, row, col);
            if (!isValid(newPosition[0], newPosition[1], m, n)) {
                queue.offer(currentDirection);
                currentDirection = queue.poll();
                newPosition = getNewRowAndNewCol(currentDirection, row, col);
            }

            currentPosition = newPosition;
            seenCount++;
        }

        return list;
    }

    private boolean isValid(int row, int col, int m, int n) {
        return row >= 0 && row < m && col >= 0 && col < n && !seen[row][col];
    }

    private int[] getNewRowAndNewCol(String currentDirection, int row, int col) {
        int[] move = map.get(currentDirection);
        int newRow = row + move[0];
        int newCol = col + move[1];
        return new int[] {newRow, newCol};
    }
}
