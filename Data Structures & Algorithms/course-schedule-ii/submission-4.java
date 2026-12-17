class Solution {
    List<List<Integer>> graph = new ArrayList<>();
    boolean[] visiting;
    int[] res;
    int index = 0;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        visiting = new boolean[numCourses];
        res = new int[numCourses];
        index = numCourses - 1;

        for (int i = 0; i < numCourses; i++) {
            graph.add(i, new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i)) {
                return new int[0];
            }
        }

        return res;
    }

    private boolean dfs(int course) {
        if (visiting[course]) {
            return false;
        }
        if (graph.get(course) == null) {
            return true;
        }
        
        visiting[course] = true;
        for (int c : graph.get(course)) {
            if (!dfs(c)) {
                return false;
            }
        }
        visiting[course] = false;
        graph.set(course, null);
        res[index] = course;
        index--;
        return true;
    }
}
