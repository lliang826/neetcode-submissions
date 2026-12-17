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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode res = new ListNode();
        ListNode curr = res;
        int carryOver = 0;

        while (l1 != null && l2 != null) {
            int sum = l1.val + l2.val + carryOver;
            int remainder = sum % 10;
            carryOver = sum / 10;
            
            ListNode node = new ListNode(remainder);
            curr.next = node;
            curr = node;

            l1 = l1.next;
            l2 = l2.next;
        }

        while (l1 != null) {
            int sum = l1.val + carryOver;
            int remainder = sum % 10;
            carryOver = sum / 10;

            ListNode node = new ListNode(remainder);
            curr.next = node;
            curr = node;
            l1 = l1.next;
        }

        while (l2 != null) {
            int sum = l2.val + carryOver;
            int remainder = sum % 10;
            carryOver = sum / 10;

            ListNode node = new ListNode(remainder);
            curr.next = node;
            curr = node;
            l2 = l2.next;
        }

        if (carryOver == 1) {
            ListNode node = new ListNode(1);
            curr.next = node;
            curr = node;
        }

        return res.next;
    }
}
