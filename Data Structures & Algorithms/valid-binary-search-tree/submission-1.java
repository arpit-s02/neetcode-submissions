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
    public boolean isValidBSTHelper(TreeNode root, int minVal, int maxVal) {
        if(root == null) return true;

        boolean isRootValid = root.val >= minVal && root.val <= maxVal;

        return isRootValid
            && isValidBSTHelper(root.left, minVal, root.val - 1)
            && isValidBSTHelper(root.right, root.val + 1, maxVal);
    }

    public boolean isValidBST(TreeNode root) {
        return isValidBSTHelper(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
