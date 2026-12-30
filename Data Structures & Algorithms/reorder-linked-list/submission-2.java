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
        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode mid = slow;
        ListNode curr = mid.next;
        ListNode prev = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        mid.next = null;

        curr = new ListNode();
        while (head != null && prev != null) {
            ListNode headNext = head.next;
            ListNode prevNext = prev.next;

            curr.next = head;
            curr = curr.next;
            curr.next = prev;
            curr = curr.next;

            head = headNext;
            prev = prevNext;
        }

        if (head != null) {
            curr.next = head;
        }
    }
}
