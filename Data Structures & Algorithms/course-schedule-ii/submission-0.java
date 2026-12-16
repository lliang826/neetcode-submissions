class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegrees = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            indegrees[p[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int[] res = new int[numCourses];
        int index = 0;

        for (int i = 0; i < indegrees.length; i++) {
            if (indegrees[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int course = queue.poll();
                res[index] = course;
                index++;

                for (int c : graph.get(course)) {
                    indegrees[c]--;
                    if (indegrees[c] == 0) {
                        queue.offer(c);
                    }
                }
            }
        }

        return index == numCourses ? res : new int[0];
    }
}
