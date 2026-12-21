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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null){
            return "null";
        }
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);
        StringBuilder str = new StringBuilder();
        while(!que.isEmpty()){
            int size = que.size();
            for(int i = 0 ; i < size; i++){
                TreeNode cur = que.poll();
                if(cur == null){
                    str.append("null,");
                }
                else{
                    str.append(cur.val);
                    str.append(",");
                    que.offer(cur.left);
                    que.offer(cur.right);
                }
            }
        }
        return str.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] nodeVals = data.split(",");
        if(nodeVals[0] == "null"){
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(nodeVals[0]));
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);
        int i = 1;
        while(!que.isEmpty()){
            TreeNode current = que.poll();
            if(!nodeVals[i].equals("null")){
                current.left = new TreeNode(Integer.parseInt(nodeVals[i]));
                que.offer(current.left);
            }
            i++;
            if(!nodeVals[i].equals("null")){
                current.right = new TreeNode(Integer.parseInt(nodeVals[i]));
                que.offer(current.right);
            }
            i++;
        }

        return root;        
    }
}
