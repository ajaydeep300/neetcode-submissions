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

        Set<Integer> detectCycle = new HashSet<>();
        if(!dfs(adj, detectCycle, -1, 0)){
            return false;
        }

        return n == detectCycle.size();
    }

    public boolean dfs(Map<Integer, List<Integer>> adj, Set<Integer> detectCycle, int prevCourse, int course){
        if(detectCycle.contains(course)){
            return false;
        }

        detectCycle.add(course);
        for(int nextNode : adj.get(course)){
            if(nextNode == prevCourse){
                continue;
            }
            if(!dfs(adj,detectCycle,course, nextNode)){
                return false;
            }
        }

        return true;
    }
}
