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
        Map<TreeNode, Integer> map = new HashMap<>();
        Stack<TreeNode> stack = new Stack<>();

        map.put(root, root.val);
        stack.push(root);

        while(!stack.isEmpty()){
            TreeNode cur = stack.pop();
            if(cur.right != null){
                map.put(cur.right, Math.max(map.get(cur), cur.right.val));
                stack.push(cur.right);
            }
            if(cur.left != null){
                map.put(cur.left, Math.max(map.get(cur), cur.left.val));
                stack.push(cur.left);
            }
        }

        int result = 0;

        for(Map.Entry<TreeNode, Integer> entry : map.entrySet()){
            if(entry.getKey().val >= entry.getValue()){
                result++;
            }
        }

        return result;
    }
}
