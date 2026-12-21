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
        Map<TreeNode, Integer> maxMap = new HashMap<>();
        Stack<TreeNode> stack = new Stack<>();

        stack.add(root);
        maxMap.put(root, root.val);

        while(!stack.isEmpty()){
            TreeNode cur = stack.pop();
            if(cur.right != null){
                maxMap.put(cur.right, Math.max(maxMap.get(cur), cur.right.val));
                stack.add(cur.right);
            }
            if(cur.left != null){
                maxMap.put(cur.left, Math.max(maxMap.get(cur), cur.left.val));
                stack.add(cur.left);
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
