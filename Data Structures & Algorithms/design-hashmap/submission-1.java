class ListNode {
    int key;
    int val;
    ListNode next;

    public ListNode(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class MyHashMap {
    ListNode[] buckets;
    int numBuckets = 100001;

    public MyHashMap() {
        buckets = new ListNode[numBuckets];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ListNode(-1, -1);
        }
    }
    
    public void put(int key, int value) {
        int index = getIndex(key);
        ListNode curr = buckets[index];
        ListNode prev = new ListNode(-1, -1);

        while (curr != null && curr.key != key) {
            prev = curr;
            curr = curr.next;
        }

        if (curr != null && curr.key == key) {
            curr.val = value;
        } else if (curr == null) {
            ListNode newPair = new ListNode(key, value);
            prev.next = newPair;
        }
    }
    
    public int get(int key) {
        int index = getIndex(key);
        ListNode curr = buckets[index];

        while (curr != null && curr.key != key) {
            curr = curr.next;
        }
        return curr == null ? -1 : curr.val;
    }
    
    public void remove(int key) {
        int index = getIndex(key);
        ListNode curr = buckets[index];
        ListNode prev = new ListNode(-1, -1);

        while (curr != null && curr.key != key) {
            prev = curr;
            curr = curr.next;
        }
        if (curr != null && curr.key == key) {
            prev.next = curr.next;
        }
    }

    private int getIndex(int key) {
        return key % numBuckets;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */