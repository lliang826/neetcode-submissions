class ListNode {
    int key;
    int value;
    ListNode next;
    ListNode prev;

    public ListNode(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    Map<Integer, ListNode> map = new HashMap<>();
    ListNode head;
    ListNode tail;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new ListNode(0, 0);
        tail = new ListNode(0, 0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        ListNode node = map.get(key);
        removeNodeFromList(node);
        addNodeToListEnd(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if (!map.containsKey(key)) {
            ListNode node = new ListNode(key, value);
            addNodeToListEnd(node);
            map.put(key, node);
            if (map.size() > capacity) {
                map.remove(head.next.key);
                removeNodeFromList(head.next);
            }
        } else {
            ListNode node = map.get(key);
            removeNodeFromList(node);
            node.value = value;
            addNodeToListEnd(node);
        }
    }

    private void removeNodeFromList(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addNodeToListEnd(ListNode node) {
        node.next = tail;
        node.prev = tail.prev;
        tail.prev.next = node;
        tail.prev = node;
    }
}
