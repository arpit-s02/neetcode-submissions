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

    public int maxPathSumHelper(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int left = maxPathSumHelper(root.left);
        int right = maxPathSumHelper(root.right);

        int maxWithoutSplit = root.val + Math.max(left, Math.max(right, 0));
        result = Math.max(result, Math.max(left + right + root.val, maxWithoutSplit));

        return maxWithoutSplit;
    }

    public int maxPathSum(TreeNode root) {
        result = root != null ? root.val : 0;
        maxPathSumHelper(root);
        return result;
    }
}
