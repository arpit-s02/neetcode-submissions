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
        int carry = 0;
        ListNode temp = new ListNode(-1);
        ListNode tail = temp;
        ListNode curr1 = l1;
        ListNode curr2 = l2;

        while(curr1 != null || curr2 != null || carry > 0) {
            int value1 = 0;
            int value2 = 0;

            if(curr1 != null) {
                value1 = curr1.val;
            }

            if(curr2 != null) {
                value2 = curr2.val;
            }

            int sum = value1 + value2 + carry;
            int value = sum % 10;
            carry = sum / 10;

            ListNode newNode = new ListNode(value);
            tail.next = newNode;
            tail = tail.next;

            if(curr1 != null) {
                curr1 = curr1.next;
            }

            if(curr2 != null) {
                curr2 = curr2.next;
            }
        }

        return temp.next;
    }
}
