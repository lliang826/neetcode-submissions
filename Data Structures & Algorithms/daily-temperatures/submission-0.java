class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Stack<int[]> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek()[0]) {
                int[] popped = stack.pop();
                res[popped[1]] = i - popped[1];
            }
            stack.push(new int[]{temperatures[i], i});
        }

        return res;
    }
}


/*
descending order, monotonic stack, larger values at the bottom

[73,74,75,71,69,72,76,73]
[1,  1, 4, 2, 1, 1, 0, 0]
6



73, 7
76, 6

*/