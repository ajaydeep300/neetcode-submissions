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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null){
            return null;
        }
        if(Math.min(p.val,q.val) > root.val){
            return lowestCommonAncestor(root.right,p,q);
        }
        else if(Math.max(p.val,q.val) < root.val){
            return lowestCommonAncestor(root.left,p,q);
        }
        else{
            return root;
        }
    }
}

/*
        Map<TreeNode,TreeNode> hash = new HashMap<>();
        Stack<TreeNode> stack = new Stack<>();
        if(root == null){
            return root;
        }
        hash.put(root,null);
        stack.push(root);
        while(!hash.containsKey(p) || !hash.containsKey(q)){
            TreeNode cur = stack.pop();
            if(cur.right != null){
                hash.put(cur.right,cur);
                stack.push(cur.right);
            }
            if(cur.left != null){
                hash.put(cur.left,cur);
                stack.push(cur.left);
            }
        }

        Set<TreeNode> set = new HashSet<>();
        while(p != null){
            set.add(p);
            p = hash.get(p);
        }

        while(!set.contains(q)){
            q = hash.get(q);
        }

        return q;



*/
