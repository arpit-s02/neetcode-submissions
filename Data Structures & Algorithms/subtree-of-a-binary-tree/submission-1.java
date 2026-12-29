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
    public boolean doTreesMatch(TreeNode rootOne, TreeNode rootTwo) {
        if(rootOne == null && rootTwo == null) return true;
        if(rootOne == null || rootTwo == null) return false;

        return rootOne.val == rootTwo.val &&
            doTreesMatch(rootOne.left, rootTwo.left) &&
            doTreesMatch(rootOne.right, rootTwo.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(subRoot == null) return true;
        if(root == null) return false;

        return doTreesMatch(root, subRoot)
            || isSubtree(root.left, subRoot)
            || isSubtree(root.right, subRoot);
    }
}
