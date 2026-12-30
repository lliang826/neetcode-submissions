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
        List<ListNode> list = new ArrayList<>();
        int size = 0;

        ListNode curr = head;
        while (curr != null) {
            list.add(curr);
            curr = curr.next;
            size++;
        }

        ListNode dummy = new ListNode();
        curr = dummy;

        int left = 0;
        int right = size - 1;
        while (left <= right) {
            curr.next = list.get(left);
            curr = curr.next;
            if (left != right) {
                curr.next = list.get(right);
                curr = curr.next;
            }
            left++;
            right--;
        }

        curr.next = null;
    }
}
