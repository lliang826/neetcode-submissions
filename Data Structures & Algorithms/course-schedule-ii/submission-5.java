class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        int[] indegrees = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            int a = p[0];
            int b = p[1];
            list.get(b).add(a);
            indegrees[a]++;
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
                int node = queue.poll();
                res[index] = node;
                index++;

                for (int course : list.get(node)) {
                    indegrees[course]--;
                    if (indegrees[course] == 0) {
                        queue.offer(course);
                    }
                }
            }
        }

        return index == numCourses ? res : new int[0];
    }
}
