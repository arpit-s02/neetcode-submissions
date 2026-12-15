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

        if(tail == null) {
            if(curr1 != null) {
                return curr1;
            }
            else {
                return curr2;
            }
        }
        else {
            if(curr1 != null) {
                tail.next = curr1;
            }
            else{
                tail.next = curr2;
            }
        }

        return head;
    }
}