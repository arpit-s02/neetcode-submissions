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
    int preRootIndex;

    public TreeNode buildTree(
        int[] preorder, HashMap<Integer, Integer> inOrderIndices,
        int inStart, int inEnd
    ) {
        if(inStart > inEnd) {
            return null;
        }

        int rootVal = preorder[preRootIndex++];
        int inRootIndex = inOrderIndices.get(rootVal);
        int leftElements = inRootIndex - inStart;

        TreeNode left = buildTree(
            preorder, inOrderIndices, inStart, inRootIndex - 1
        );

        TreeNode right = buildTree(
            preorder, inOrderIndices, inRootIndex + 1, inEnd
        );

        return new TreeNode(rootVal, left, right);
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> inOrderIndices = new HashMap<>();
        preRootIndex = 0;

        for(int i = 0; i < inorder.length; i++) {
            inOrderIndices.put(inorder[i], i);
        }

        return buildTree(preorder, inOrderIndices, 0, inorder.length - 1);
    }
}
