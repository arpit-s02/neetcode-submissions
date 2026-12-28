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
    boolean isBalanced;

    public int isBalancedHelper(TreeNode root) {
        if(root == null) {
            return 0;
        }

        if(!this.isBalanced) {
            return 0;
        }

        int leftDepth = isBalancedHelper(root.left);
        int rightDepth = isBalancedHelper(root.right);

        if(this.isBalanced) {
            this.isBalanced = Math.abs(rightDepth - leftDepth) <= 1;
        }

        return Math.max(leftDepth, rightDepth) + 1;
    }

    public boolean isBalanced(TreeNode root) {
        this.isBalanced = true;

        isBalancedHelper(root);

        return this.isBalanced;
    }
}
