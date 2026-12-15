/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;

        }
        
        Map<Node, Node> map = new HashMap<>();
        Node originalHead = head;

        while (head != null) {
            Node node = new Node(head.val);
            map.put(head, node);
            head = head.next;
        }

        head = originalHead;
        while (head != null) {
            Node curr = map.get(head);
            curr.next = map.get(head.next);
            curr.random = map.get(head.random);
            head = head.next;
        }

        return map.get(originalHead);
    }
}
