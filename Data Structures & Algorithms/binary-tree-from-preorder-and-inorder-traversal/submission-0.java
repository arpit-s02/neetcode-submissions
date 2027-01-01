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
    public TreeNode buildTree(
        int[] preorder, int[] inorder, HashMap<Integer, Integer> inOrderIndices,
        int preStart, int preEnd, int inStart, int inEnd
    ) {
        if(preStart > preEnd || inStart > inEnd) {
            return null;
        }

        int rootIndex = preStart;
        int inRootIndex = inOrderIndices.get(preorder[rootIndex]);
        int leftElements = inRootIndex - inStart;

        TreeNode left = buildTree(
            preorder, inorder, inOrderIndices, 
            rootIndex + 1, rootIndex + leftElements, inStart, inRootIndex - 1
        );

        TreeNode right = buildTree(
            preorder, inorder, inOrderIndices, 
            rootIndex + leftElements + 1, preEnd, inRootIndex + 1, inEnd
        );

        return new TreeNode(preorder[rootIndex], left, right);
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> inOrderIndices = new HashMap<>();

        for(int i = 0; i < inorder.length; i++) {
            inOrderIndices.put(inorder[i], i);
        }

        return buildTree(preorder, inorder, inOrderIndices, 0, preorder.length - 1, 0, inorder.length - 1);
    }
}
