class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i < numCourses; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            adj.get(pre[0]).add(pre[1]);
        }

        Set<Integer> visit = new HashSet<>();
        for(int i = 0; i < numCourses; i++){
            if(!dfs(adj, visit, i)){
                return false;
            }
        }

        return true;
    }

    public boolean dfs(Map<Integer, List<Integer>> adj, Set<Integer> visit, int course){
        if(visit.contains(course)){
            return false;
        }
        if(adj.get(course).size() == 0){
            return true;
        }

        visit.add(course);

        for(int pre : adj.get(course)){
            if(!dfs(adj,visit, pre)){
                return false;
            }
        }

        visit.remove(course);
        adj.put(course, new ArrayList<>());
        return true;
    }
}
