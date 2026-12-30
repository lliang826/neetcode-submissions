/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        int index = 0;
        ListNode curr = head;
        Map<Integer, ListNode> map = new HashMap<>();

        while (curr != null) {
            map.put(index, curr);
            curr = curr.next;
            index++;
        }

        index--;
        ListNode dummy = new ListNode();
        curr = dummy;
        for (int i = 0; i <= (index / 2); i++) {
            curr.next = map.get(i);
            curr = curr.next;
            if (map.containsKey(index - i)) {
                curr.next = map.get(index - i);
                curr = curr.next;
            }
        }

        curr.next = null;
    }
}

/*

0   1
1   2
2   3
3   4


*/