/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {
    void serializeHelper(TreeNode root, StringBuilder str) {
        if(root == null) {
            str.append("N,");
            return;
        }

        str.append(root.val).append(",");
        serializeHelper(root.left, str);
        serializeHelper(root.right, str);
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder str = new StringBuilder();
        serializeHelper(root, str);

        return str.toString();
    }

    TreeNode deserializeHelper(Queue<String> queue) {
        String val = queue.poll();
        if(val.equals("N")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(val));
        root.left = deserializeHelper(queue);
        root.right = deserializeHelper(queue);

        return root;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> queue = new ArrayDeque<>(
            List.of(data.split(","))
        );

        return deserializeHelper(queue);
    }
}
