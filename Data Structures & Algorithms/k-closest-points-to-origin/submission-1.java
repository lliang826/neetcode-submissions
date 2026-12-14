class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points, (a, b) -> {
            return Double.compare(getDistance(a), getDistance(b));
        });

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = points[i];
        }
        return res;
    }

    private double getDistance(int[] point) {
        return Math.pow(point[0], 2) + Math.pow(point[1], 2);
    }
}
