class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int p : piles) {
            right = Math.max(right, p);
        }

        while (left <= right) {
            int mid = (right - left) / 2 + left;
            if (check(mid, piles, h)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return right + 1;
    }

    private boolean check(int k, int[] piles, int h) {
        int total = 0;
        for (int p : piles) {
            total += Math.ceil((double) p / k);
        }
        return total <= h;
    }
}

/*

1
25
mid = 13

14
25
mid = 19

25
25
mid = 25

25
24


*/