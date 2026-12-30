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
    int index;

    public TreeNode kthSmallestHelper(TreeNode root, int k) {
        if(root == null){
            return root;
        }

        TreeNode left = kthSmallestHelper(root.left, k);
        if(left != null) return left;

        index++;
        if(index == k) return root;

        return kthSmallestHelper(root.right, k);
    }

    public int kthSmallest(TreeNode root, int k) {
        this.index = 0;
        return kthSmallestHelper(root, k).val;
    }
}
