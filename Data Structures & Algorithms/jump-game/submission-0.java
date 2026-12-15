class Solution {
    public boolean canJump(int[] nums) {
        int jumps = 0;
        int index = 0;
        while (jumps >= 0 && index < nums.length) {
            if (index == nums.length - 1) {
                return true;
            }
            jumps = Math.max(jumps, nums[index]);
            index++;
            jumps--;
        }

        return index >= nums.length - 1 && jumps >= 0;
    }
}



/*

jumps = 0
index = 4

*/