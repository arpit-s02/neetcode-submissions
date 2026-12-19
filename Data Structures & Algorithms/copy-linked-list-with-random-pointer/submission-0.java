/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node, Node> correspondants = new HashMap<>();
        Node temp = new Node(-1); // extra node at the start
        temp.next = head;
        Node newTail = temp;
        Node curr = head;

        while(curr != null) {
            Node newNode = new Node(curr.val);
            newTail.next = newNode;
            newTail = newNode;

            correspondants.put(curr, newNode);
            curr = curr.next;
        }

        curr = head;

        while(curr != null) {
            correspondants.get(curr).random = correspondants.get(curr.random);
            curr = curr.next;
        }

        return temp.next;
    }
}
