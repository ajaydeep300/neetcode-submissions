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
    Map<Integer, Integer> map;
    int preLeft;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        preLeft = 0;

        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return buildTree(0, preorder.length - 1, preorder);

    }

    public TreeNode buildTree(int left, int right, int[] preorder){

        if(preLeft >= preorder.length || left > right){
            return null;
        }
        TreeNode root = new TreeNode(preorder[preLeft]);
        int rootIndex = map.get(preorder[preLeft]);
        preLeft++;

        root.left = buildTree(left, rootIndex - 1, preorder);
        root.right = buildTree(rootIndex + 1, right, preorder);


        return root;
    }
}
