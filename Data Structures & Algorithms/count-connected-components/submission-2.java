class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i < n ; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Set<Integer> set = new HashSet<>();
        int result = 0;

        for(int i = 0; i < n; i++){
            if(!set.contains(i)){
                dfs(adj,set,i);
                result++;
            }
        }
        return result;
    }

    public void dfs(Map<Integer, List<Integer>> adj, Set<Integer> visit, int node){
        visit.add(node);

        for(int neighbor : adj.get(node)){
            if(!visit.contains(neighbor)){
                dfs(adj,visit,neighbor);
            }
        }
    }
}
