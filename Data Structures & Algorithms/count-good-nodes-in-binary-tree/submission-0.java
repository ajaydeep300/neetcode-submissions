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
        int result =0;
        if(root == null){
            return result;
        }
        Map<TreeNode, Integer> map = new HashMap<>();
        Stack<TreeNode> dfsStack = new Stack<>();
        dfsStack.push(root);
        map.put(root, root.val);
        while(!dfsStack.isEmpty()){
            TreeNode cur = dfsStack.pop();
            if(cur.right != null){
                map.put(cur.right, Math.max(cur.right.val, map.get(cur)));
                dfsStack.push(cur.right);
            }
            if(cur.left != null){
                map.put(cur.left, Math.max(cur.left.val, map.get(cur)));
                dfsStack.push(cur.left);
            }
        }

        for(Map.Entry<TreeNode, Integer> entry : map.entrySet()){
            if(entry.getKey().val >= entry.getValue()){
                result++;
            }
        }
        return result;
    }
}
