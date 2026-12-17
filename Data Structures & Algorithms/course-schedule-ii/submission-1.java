class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegrees = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
            indegrees.put(i, 0);
        }

        for (int i = 0; i < prerequisites.length; i++) {
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegrees.put(prerequisites[i][0], indegrees.get(prerequisites[i][0]) + 1);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int[] res = new int[numCourses];
        int index = 0;

        for (Map.Entry<Integer, Integer> entry : indegrees.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int course = queue.poll();
                res[index] = course;
                index++;

                for (int c : graph.get(course)) {
                    indegrees.put(c, indegrees.get(c) - 1);
                    if (indegrees.get(c) == 0) {
                        queue.offer(c);
                    }
                }
            }
        }

        return index == numCourses ? res : new int[0];
    }
}
