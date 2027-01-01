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
    StringBuilder str;
    int index;

    void serializeHelper(TreeNode root) {
        if(root == null) {
            str.append("N,");
            return;
        }

        str.append(root.val + ",");
        serializeHelper(root.left);
        serializeHelper(root.right);
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        str = new StringBuilder("");
        serializeHelper(root);

        return str.toString();
    }

    TreeNode deserializeHelper(String data) {
        if(index >= data.length() || data.charAt(index) == 'N') {
            index += 2;
            return null;
        }

        StringBuilder num = new StringBuilder("");

        while(data.charAt(index) != ',') {
            num.append(data.charAt(index));
            index++;
        }

        TreeNode root = new TreeNode(Integer.parseInt(num.toString()));
        index++;
        root.left = deserializeHelper(data);
        root.right = deserializeHelper(data);

        return root;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        index = 0;

        return deserializeHelper(data);
    }
}
