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
    int getListSize(ListNode head) {
        int size = 0;
        ListNode curr = head;

        while(curr != null) {
            size++;
            curr = curr.next;
        }

        return size;
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        int listLength = getListSize(head);
        int indexToRemove = listLength - n;
        int index = 0;

        ListNode temp = new ListNode(-1); // extra node at start
        temp.next = head;
        ListNode prev = temp;
        ListNode curr = head;

        while(curr != null) {
            if(index == indexToRemove) {
                prev.next = curr.next;
                break;
            }

            prev = curr;
            curr = curr.next;
            index++;
        }

        return temp.next;
    }
}
