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
        StringBuilder str = new StringBuilder();
        if(root == null){
            return "null";
        }
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);
        while(!que.isEmpty()){
            int size = que.size();
            for(int i = 0; i < size; i++){
                TreeNode cur = que.remove();
                if(cur == null){
                    str.append("null,");
                }else{
                    str.append(cur.val).append(",");
                    que.offer(cur.left);
                    que.offer(cur.right);
                }
            }
        }

        return str.toString();

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] vals = data.split(",");
        if(vals[0] == "null"){
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(root);
        int i = 1;
        while(!que.isEmpty()){
            TreeNode cur = que.poll();
            if(!vals[i].equals("null")){
                cur.left = new TreeNode(Integer.parseInt(vals[i]));
                que.offer(cur.left);
            }
            i++;
            if(!vals[i].equals("null")){
                cur.right = new TreeNode(Integer.parseInt(vals[i]));
                que.offer(cur.right);
            }
            i++;
        }

        return root;
    }
}
