class Node {
    int key;
    int val;
    Node prev = null;
    Node next = null;

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class LRUCache {
    HashMap<Integer, Node> mp;
    Node left;
    Node right;
    int capacity = 0;

    public LRUCache(int capacity) {
        mp = new HashMap<>();
        left = new Node(-1, -1);
        right = new Node(-1, -1);
        left.next = right;
        right.prev = left;
        this.capacity = capacity;
    }

    void remove(Node node) {
        Node nodePrev = node.prev;
        Node nodeNext = node.next;
        nodePrev.next = nodeNext;
        nodeNext.prev = nodePrev;
    }

    void insert(Node node) {
        Node rightNodePrev = right.prev;
        rightNodePrev.next = node;
        node.prev = rightNodePrev;
        node.next = right;
        right.prev = node;
    }
    
    public int get(int key) {
        if(!mp.containsKey(key)) {
            return -1;
        }

        Node node = mp.get(key);

        // Remove from current position
        remove(node);

        // Insert at right most
        insert(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        if(!mp.containsKey(key) && mp.size() == capacity) {
            Node nodeToRemove = left.next;
            remove(nodeToRemove);
            mp.remove(nodeToRemove.key);
        }

        if(mp.containsKey(key)) {
            Node nodeToRemove = mp.get(key);
            remove(nodeToRemove);
        }

        Node newNode = new Node(key, value);
        insert(newNode);
        mp.put(key, newNode);
    }
}
