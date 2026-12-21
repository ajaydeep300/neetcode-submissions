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
    public Map<Integer,Integer> hash = new HashMap<>();
    public int preLeft = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        hash = new HashMap<>();
        preLeft = 0;
        for(int i = 0; i < inorder.length; i++){
            hash.put(inorder[i],i);
        }
        return recurse(0,preorder.length - 1, preorder);
    }

    public TreeNode recurse(int left, int right, int[] preorder){
        if(left > right || preLeft > preorder.length -1){
            return null;
        }
        int rootVal = preorder[preLeft];
        preLeft++;
        TreeNode root = new TreeNode(rootVal);
        int index = hash.get(rootVal);

        root.left = recurse(left,index-1,preorder);
        root.right = recurse(index+1,right,preorder);

        return root;

    }
}
