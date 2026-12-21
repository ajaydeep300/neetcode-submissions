class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i < numCourses; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            adj.get(pre[0]).add(pre[1]);
        }

        int[] visit = new int[numCourses];
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            if(!dfs(adj,visit,i, result)){
                return new int[]{}; 
            }
        }

        int[] output = new int[numCourses];
        for(int ind = 0; ind < numCourses; ind++){
            output[ind] = result.get(ind);
        }

        return output;
    }

    public boolean dfs(Map<Integer, List<Integer>> adj, int[] visit, int course, List<Integer> result){
        if(visit[course] == 1){
            return false;
        }
        if(visit[course] == 2){
            return true;
        }

        visit[course] = 1;
        for(int pre : adj.get(course)){
            if(!dfs(adj,visit,pre, result)){
                return false;
            }
        }

        result.add(course);
        System.out.println(course);
        visit[course] = 2;

        return true;
    }
}
