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
    public int isBalancedHelper(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int leftDepth = isBalancedHelper(root.left);
        if(leftDepth == -1) return -1;

        int rightDepth = isBalancedHelper(root.right);
        if(rightDepth == -1) return -1;

        boolean isBalanced = Math.abs(rightDepth - leftDepth) <= 1;
        return isBalanced ? Math.max(leftDepth, rightDepth) + 1 : -1;
    }

    public boolean isBalanced(TreeNode root) {
        int height = isBalancedHelper(root);

        return height >= 0;
    }
}
