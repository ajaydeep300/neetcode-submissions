class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i < n; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Set<Integer> visit = new HashSet<>();
        if(!dfs(adj, visit, 0, -1)){
            return false;
        }

        return n == visit.size();
    }

    public boolean dfs(Map<Integer, List<Integer>> adj, Set<Integer> visit, int node, int prevNode){
        if(visit.contains(node)){
            return false;
        }
        visit.add(node);

        for(int neighbor : adj.get(node)){
            if(neighbor == prevNode){
                continue;
            }
            if(!dfs(adj, visit, neighbor, node)){
                return false;
            }
        }

        return true;
    }
}
