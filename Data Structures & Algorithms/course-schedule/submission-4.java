class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        Map<Integer, Integer> indegrees = new HashMap<>();

        for (int i = 0; i < numCourses; i++) {
            map.put(i, new ArrayList<>());
            indegrees.put(i, 0);
        }

        for (int i = 0; i < prerequisites.length; i++) {
            map.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegrees.put(prerequisites[i][0], indegrees.getOrDefault(prerequisites[i][0], 0) + 1);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> processed = new HashSet<>();

        for (Map.Entry<Integer, Integer> entry : indegrees.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
                processed.add(entry.getKey());
            }
        }

        while (!queue.isEmpty()) {
            int course = queue.poll();

            for (int c : map.get(course)) {
                indegrees.put(c, indegrees.get(c) - 1);
                if (indegrees.get(c) == 0) {
                    queue.offer(c);
                    processed.add(c);
                }
            }
        }

        return processed.size() == numCourses;
    }
}
