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
        StringBuilder sb = new StringBuilder();
        que.offer(root);
        while(!que.isEmpty()){
            int size  = que.size();
            for(int i = 0; i < size; i++){
                TreeNode cur = que.poll();
                if(cur == null){
                    sb.append("null,");
                }
                else{
                    sb.append(Integer.toString(cur.val));
                    sb.append(",");
                    que.offer(cur.left);
                    que.offer(cur.right);
                }
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.equals("null")){
            return null;
        }
        String[] nodeVals = data.split(",");
        Queue<TreeNode> que = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(nodeVals[0]));
        que.offer(root);
        int ind = 1;
        while(!que.isEmpty()){
            TreeNode cur = que.poll();
            if(!nodeVals[ind].equals("null")){
                cur.left = new TreeNode(Integer.parseInt(nodeVals[ind]));
                que.offer(cur.left);
            }
            ind++;
            if(!nodeVals[ind].equals("null")){
                cur.right = new TreeNode(Integer.parseInt(nodeVals[ind]));
                que.offer(cur.right);
            }
            ind++;
        }

        return root;
    }
}


