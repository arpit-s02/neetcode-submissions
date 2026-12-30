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
    public int kthSmallest(TreeNode root, int k) {
        TreeNode curr = root;
        Stack<TreeNode> stack = new Stack<>();
        int index = 0;

        while(curr != null || !stack.empty()) {
            if(curr != null) {
                stack.add(curr);
                curr = curr.left;
                continue;
            }

            curr = stack.pop();
            index++;

            if(index == k) return curr.val;

            curr = curr.right;
        }

        return -1;
    }
}
