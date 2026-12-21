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
    ListNode getGroupTail(ListNode prevGroupTail, int k) {
        int count = 0;
        ListNode curr = prevGroupTail;

        while(curr != null && count < k) {
            curr = curr.next;
            count++;
        }

        return curr;
    }

    void reverse(ListNode prevGroupTail) {
        ListNode prev = null;
        ListNode curr = prevGroupTail.next;

        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // prevGroupTail.next.next = null;
        prevGroupTail.next = prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = new ListNode(-1);
        temp.next = head;

        ListNode prevGroupTail = temp;

        while(true) {
            ListNode groupTail = getGroupTail(prevGroupTail, k);

            if(groupTail == null) {
                break;
            }

            ListNode nextNode = groupTail.next;
            ListNode groupHead = prevGroupTail.next;

            groupTail.next = null;

            reverse(prevGroupTail);

            prevGroupTail = groupHead;
            prevGroupTail.next = nextNode;
        }

        return temp.next;
    }

}
