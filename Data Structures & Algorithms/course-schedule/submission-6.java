class Solution {
    Map<Integer, List<Integer>> map;
    Set<Integer> visiting;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        map = new HashMap<>();
        visiting = new HashSet<>();

        for (int i = 0; i < numCourses; i++) {
            map.put(i, new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            map.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int course) {
        if (visiting.contains(course)) {
            return false;
        }
        if (!map.containsKey(course)) {
            return true;
        }
        visiting.add(course);
        for (int c : map.get(course)) {
            if (!dfs(c)) {
                return false;
            }
        }
        visiting.remove(course);
        map.remove(course);
        return true;
    }
}
