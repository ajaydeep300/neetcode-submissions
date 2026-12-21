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

    Map<Integer, Integer> hash;
    int preLeft;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        hash = new HashMap<>();
        preLeft = 0;
        for(int i = 0; i < inorder.length; i++){
            hash.put(inorder[i], i);
        }
        TreeNode result = buildTree(0, preorder.length - 1, preorder);
        return result;
    }

    public TreeNode buildTree(int left, int right, int[] preorder){
        if(left > right || preLeft > preorder.length - 1){
            return null;
        }

        int rootVal = preorder[preLeft];
        preLeft++;
        TreeNode root = new TreeNode(rootVal);
        int rootIndex = hash.get(rootVal);

        root.left = buildTree(left, rootIndex - 1, preorder);
        root.right = buildTree(rootIndex + 1, right, preorder);

        return root;
    }
}
