class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        int[] indegrees = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            int a = p[0];
            int b = p[1];
            list.get(b).add(a);
            indegrees[a] += 1;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indegrees.length; i++) {
            if (indegrees[i] == 0) {
                queue.offer(i);
            }
        }

        int processedCount = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processedCount += 1;

            for (int neighbor : list.get(course)) {
                indegrees[neighbor] -= 1;
                if (indegrees[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return processedCount == numCourses;
    }
}


/*

0 -> 1

*/