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

class Solution {
    int result;

    void goodNodesHelper(TreeNode root, int maxVal) {
        if(root == null) return;

        if(root.val >= maxVal) result++;

        goodNodesHelper(root.left, Math.max(maxVal, root.val));
        goodNodesHelper(root.right, Math.max(maxVal, root.val));
    }

    public int goodNodes(TreeNode root) {
        this.result = 0;
        goodNodesHelper(root, Integer.MIN_VALUE);
        return this.result;
    }
}
