class Solution {
    private List<List<Integer>> list;
    private boolean[] seen;

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        list = new ArrayList<>();
        seen = new boolean[n];
        int count = 0;

        buildGraph(isConnected, n);

        for (int i = 0; i < list.size(); i++) {
            if (!seen[i]) {
                count++;
                dfs(i);
            }
        }

        return count;
    }

    private void dfs(int i) {
        seen[i] = true;
        for (Integer city : list.get(i)) {
            if (!seen[city]) {
                dfs(city);
            }
        }
    }

    private void buildGraph(int[][] isConnected, int n) {
        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());

            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    list.get(i).add(j);
                }
            }
        }
    }
}