class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i < n; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] pre : edges){
            adj.get(pre[0]).add(pre[1]);
            adj.get(pre[1]).add(pre[0]);
        }

        Set<Integer> visit = new HashSet<>();
        int result = 0;
        for(int i = 0; i < n ; i++){
            if(!visit.contains(i)){
                dfs(adj, visit, i);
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
