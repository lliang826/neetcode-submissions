class PreviousTaskCycle {
    char c;
    int cycle;

    public PreviousTaskCycle(char c, int cycle) {
        this.c = c;
        this.cycle = cycle;
    }
}

class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : tasks) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> {
            return map.get(b) - map.get(a);
        });
        for (char key : map.keySet()) {
            maxHeap.offer(key);
        }

        int count = 0;
        Queue<PreviousTaskCycle> queue = new ArrayDeque<>();

        while (!maxHeap.isEmpty() || !queue.isEmpty()) {
            count++;
            
            if (!maxHeap.isEmpty()) {
                Character c = maxHeap.poll();
                int newFreq = map.get(c) - 1;
                map.put(c, newFreq);

                if (newFreq != 0) {
                    PreviousTaskCycle p = new PreviousTaskCycle(c, count);
                    queue.offer(p);
                }
            }
            if (!queue.isEmpty() && queue.peek().cycle + n == count) {
                PreviousTaskCycle p = queue.poll();
                maxHeap.offer(p.c);
            }
        }

        return count;
    }
}


/*

X: 2
Y: 2


A: 3
B: 1
C: 1

A 1

*/