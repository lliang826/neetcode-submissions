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
    int numBuckets = 10001;

    public MyHashMap() {
        buckets = new ListNode[numBuckets];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ListNode(-1, -1);
        }
    }
    
    public void put(int key, int value) {
        ListNode prev = findPrev(key);
        ListNode curr = prev.next;

        if (curr != null) {
            curr.val = value;
        } else {
            ListNode newPair = new ListNode(key, value);
            prev.next = newPair;
        }
    }
    
    public int get(int key) {
        ListNode prev = findPrev(key);
        ListNode curr = prev.next;
        return curr == null ? -1 : curr.val;
    }
    
    public void remove(int key) {
        ListNode prev = findPrev(key);
        ListNode curr = prev.next;

        if (curr != null) {
            prev.next = curr.next;
        }
    }

    private ListNode findPrev(int key) {
        int index = getIndex(key);
        ListNode curr = buckets[index];
        ListNode prev = null;

        while (curr != null && curr.key != key) {
            prev = curr;
            curr = curr.next;
        }

        return prev;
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