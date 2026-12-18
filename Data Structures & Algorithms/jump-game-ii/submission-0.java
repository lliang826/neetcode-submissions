class Solution {
    public int jump(int[] nums) {
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] seen = new boolean[nums.length];
        int index = 0;
        int jumps = 0;

        queue.offer(index);
        seen[index] = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int node = queue.poll();
                if (node == nums.length - 1) {
                    return jumps;
                }

                for (int next = node + 1; next <= node + nums[node] && next < nums.length; next++) {
                    if (!seen[next]) {
                        queue.offer(next);
                        seen[next] = true;
                    }
                }
            }
            jumps++;
        }

        return jumps;
    }
}


/*

2,3,1,2,0,0

*/