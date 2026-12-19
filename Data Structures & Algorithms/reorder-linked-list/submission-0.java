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
        List<ListNode> nodes = new ArrayList<>();
        ListNode current = head;

        while(current != null) {
            nodes.add(current);
            current = current.next;
        }

        int start = 0;
        int end = nodes.size() - 1;

        while(start < end) {
            nodes.get(start).next = nodes.get(end);

            if(start + 1 < end) {
                nodes.get(end).next = nodes.get(start + 1);
            }

            start++;
            end--;
        }

        nodes.get(start).next = null;
    }
}
