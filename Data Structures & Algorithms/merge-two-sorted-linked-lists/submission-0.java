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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode curr1 = list1;
        ListNode curr2 = list2;
        ListNode head = null;
        ListNode tail = null;

        while(curr1 != null && curr2 != null) {
            ListNode node = null;

            if(curr1.val < curr2.val) {
                node = curr1;
                curr1 = curr1.next;
            }
            else {
                node = curr2;
                curr2 = curr2.next;
            }

            if(head == null) {
                head = node;
                tail = node;
            }
            else {
                tail.next = node;
                tail = tail.next;
            }
        }

        while(curr1 != null) {
            if(head == null) {
                head = curr1;
                tail = curr1;
            }
            else {
                tail.next = curr1;
                tail = tail.next;
            }

            curr1 = curr1.next;
        }

        while(curr2 != null) {
            if(head == null) {
                head = curr2;
                tail = curr2;
            }
            else {
                tail.next = curr2;
                tail = tail.next;
            }

            curr2 = curr2.next;
        }

        return head;
    }
}