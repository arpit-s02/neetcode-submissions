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
    int diameter = 0;

    public int diameterOfBinaryTreeHelper(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int leftDepth = diameterOfBinaryTreeHelper(root.left);
        int rightDepth = diameterOfBinaryTreeHelper(root.right);

        int depth = Math.max(leftDepth, rightDepth) + 1;
        this.diameter = Math.max(this.diameter, leftDepth + rightDepth);

        return depth;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        int depth = diameterOfBinaryTreeHelper(root);

        return diameter;
    }
}
