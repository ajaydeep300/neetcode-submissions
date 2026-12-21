class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj = new ArrayList[numCourses];

        for(int i = 0; i < numCourses; i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] cr : prerequisites){
            adj[cr[0]].add(cr[1]);
        }

        int[] check = new int[numCourses];
        for(int i = 0; i < adj.length; i++){
            if(!dfs(adj,i,check)){
                return false;
            }
        }

        return true;
    }

    public boolean dfs(List<Integer>[] adj, int i, int[] check){
        if(check[i] == 1){
            return false;
        }
        if(check[i] == 2){
            return true;
        }
        check[i] = 1;
        for(int course : adj[i]){
            if(!dfs(adj,course,check)){
                return false;
            }
        }
        check[i] = 2;

        return true;
    }
}
