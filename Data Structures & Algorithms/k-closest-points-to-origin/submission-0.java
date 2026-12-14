class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> {
            return Double.compare(getDistance(b[0], b[1]),  getDistance(a[0], a[1]));
        });
        for (int[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = maxHeap.poll();
        }

        return res;
    }

    private double getDistance(int a, int b) {
        return Math.pow(a, 2) + Math.pow(b, 2);
    }
}
