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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        Queue<TreeNode> levelQueue = new ArrayDeque<>();
        levelQueue.add(root);

        while(!levelQueue.isEmpty()) {
            int nodes = levelQueue.size();
            List<Integer> nodeList = new ArrayList<>();

            for(int i = 0; i < nodes; i++) {
                TreeNode front = levelQueue.poll();
                nodeList.add(front.val);

                if(front.left != null) levelQueue.add(front.left);
                if(front.right != null) levelQueue.add(front.right);
            }

            result.add(nodeList);
        }

        return result;
    }
}
