class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    Set<Integer> visiting = new HashSet<>();
    int[] res;
    int index = 0;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        res = new int[numCourses];
        index = numCourses - 1;

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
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
        if (visiting.contains(course)) {
            return false;
        }
        if (!graph.containsKey(course)) {
            return true;
        }
        
        visiting.add(course);
        for (int c : graph.get(course)) {
            if (!dfs(c)) {
                return false;
            }
        }
        visiting.remove(course);
        graph.remove(course);
        res[index] = course;
        index--;
        return true;
    }
}
