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
    // [diameter, depth]
    public int[] diameterOfBinaryTreeHelper(TreeNode root) {
        if(root == null) {
            return new int[]{0, 0};
        }

        int[] left = diameterOfBinaryTreeHelper(root.left);
        int[] right = diameterOfBinaryTreeHelper(root.right);

        int depth = Math.max(left[1], right[1]) + 1;
        int diameter = Math.max(
            Math.max(left[0], right[0]), 
            left[1] + right[1]
        );

        return new int[]{diameter, depth};
    }

    public int diameterOfBinaryTree(TreeNode root) {
        return diameterOfBinaryTreeHelper(root)[0];
    }
}
