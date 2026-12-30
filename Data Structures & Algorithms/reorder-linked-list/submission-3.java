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
        Map<Integer, ListNode> map = new HashMap<>();
        int size = 0;

        ListNode curr = head;
        while (curr != null) {
            map.put(size, curr);
            curr = curr.next;
            size++;
        }

        curr = new ListNode();
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            curr.next = map.get(left);
            curr = curr.next;
            if (left != right) {
                curr.next = map.get(right);
                curr = curr.next;
            }
            left++;
            right--;
        }

        curr.next = null;
    }
}
