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
    public int goodNodes(TreeNode root) {
        if(root == null){
            return 0;
        }

        Stack<TreeNode> stack = new Stack<>();
        Map<TreeNode, Integer> maxMap = new HashMap<>();
        maxMap.put(root, root.val);
        stack.push(root);

        while(!stack.isEmpty()){
            TreeNode cur = stack.pop();
            if(cur.right != null){
                maxMap.put(cur.right, Math.max(maxMap.get(cur), cur.right.val));
                stack.push(cur.right);
            }
            if(cur.left != null){
                maxMap.put(cur.left, Math.max(maxMap.get(cur), cur.left.val));
                stack.push(cur.left);
            }
        }
        int result = 0;

        for(Map.Entry<TreeNode, Integer> entry : maxMap.entrySet()){
            if(entry.getKey().val >= entry.getValue()){
                result++;
            }
        }

        return result;
    }
}


