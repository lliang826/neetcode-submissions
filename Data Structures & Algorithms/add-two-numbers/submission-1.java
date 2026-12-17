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
    ListNode res = new ListNode();
    ListNode curr = res;
    int carryOver = 0;

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        while (l1 != null && l2 != null) {
            add(l1.val, l2.val);
            l1 = l1.next;
            l2 = l2.next;
        }

        while (l1 != null) {
            add(l1.val, 0);
            l1 = l1.next;
        }

        while (l2 != null) {
            add(0, l2.val);
            l2 = l2.next;
        }

        if (carryOver == 1) {
            add(0, 0);
        }

        return res.next;
    }

    private void add(int val1, int val2) {
        int sum = val1 + val2 + carryOver;
        int remainder = sum % 10;
        carryOver = sum / 10;
        
        ListNode node = new ListNode(remainder);
        curr.next = node;
        curr = node;
    }
}
