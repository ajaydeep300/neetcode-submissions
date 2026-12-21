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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        recurse(root);
        return max;
    }

    public int recurse(TreeNode root){
        if(root == null){
            return 0;
        }

        int left = Math.max(recurse(root.left), 0);
        int right = Math.max(recurse(root.right),0);

        max = Math.max(left + right + root.val, max);

        return root.val + Math.max(left, right);
    }
}
