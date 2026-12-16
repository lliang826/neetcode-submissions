class Solution {
    List<List<Integer>> list;
    Set<Integer> visiting;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        list = new ArrayList<>();
        visiting = new HashSet<>();

        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int[] prereq = prerequisites[i];
            list.get(prereq[1]).add(prereq[0]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i)) {
                return false;
            }
        }

        return true;    
    }

    private boolean dfs(int index) {
        if (visiting.contains(index)) {
            return false;
        }
        if (list.get(index).isEmpty()) {
            return true;
        }

        visiting.add(index);
        for (int i : list.get(index)) {
            if (!dfs(i)) {
                return false;
            }
        }
        visiting.remove(index);
        list.set(index, new ArrayList<>());
        return true;
    }
}

/*



*/