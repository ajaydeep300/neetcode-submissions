class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length > n - 1) {
            return false;
        }
        ArrayList<Integer>[] adj = new ArrayList[n];

        for(int i = 0 ; i < n ; i++){
            adj[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }
        Set<Integer> visit = new HashSet<>();

        if(!dfs(adj,visit,0,-1)){
            return false;
        }
        

        return visit.size() == n;
    }

    public boolean dfs(ArrayList<Integer>[] adj, Set<Integer> visit, int node, int parent){
        if(visit.contains(node)){
            return false;
        }
        visit.add(node);
        for(int child : adj[node]){
            if(child == parent){
                continue;
            }
            if(!dfs(adj,visit,child,node)){
                return false;
            }
        }
        return true;
    }
}
