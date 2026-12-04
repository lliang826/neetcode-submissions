class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[][] time = new double[position.length][2];
        for (int i = 0; i < position.length; i++) {
            time[i] =
                new double[] {(double) position[i], (double) (target - position[i]) / speed[i]};
        }

        Arrays.sort(time, (a, b) -> {
            return Double.compare(b[0], a[0]);
        });

        double fleetTime = time[0][1];
        int count = 1;
        for (int i = 1; i < time.length; i++) {
            if (time[i][1] > fleetTime) {
                count++;
                fleetTime = time[i][1];
            }
        }

        return count;
    }
}

/*
target = position + speed * time
target - position = speed * time
TIME = (target - position) / speed

(10 - 1) / 3 = 3    [1, 3] 1 4 7 10
(10 - 4) / 2 = 3    [4, 2] 4 6 8 10

(10 - 4) / 2 = 3    [4, 2] 4 6 8 10
(10 - 1) / 2 = 4.5  [1, 2] 1 3 5 7  9
(10 - 0) / 1 = 10   [0, 1] 0 1 2 3  4 5 6 7 8 9 10
(10 - 7) / 1 = 3    [7, 1] 7 8 9 10

(10 - 7) / 1 = 3    [7, 1] 7 8 9 10
(10 - 4) / 2 = 3    [4, 2] 4 6 8 10
(10 - 1) / 2 = 4.5  [1, 2] 1 3 5 7  9
(10 - 0) / 1 = 10   [0, 1] 0 1 2 3  4 5 6 7 8 9 10

(10 - 5) / 1 = 5    [5, 1] 5 6 7 8 9 10
(10 - 4) / 4 = 1.5  [4, 4] 4 8 12

(12 - 10) / 2 = 1   [10, 2]
(12 - 8) / 4 = 1    [8, 4]
(12 - 5) / 1 = 7    [5, 1]
(12 - 3) / 3 = 3    [3, 3]
(12 - 0) / 1 = 12   [0, 1]

(10 - 4) / 1 = 6    [4, 1]
(10 - 2) / 3 = 2.67 [2, 3]
(10 - 0) / 2 = 5    [0, 2]

1. iterate through all the positions and speeds, record the time for each car using an array
2. Sort the cars based on initial position in descending order
3. Iterate through positions and times,
*/