class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adj.put(i, new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            adj.get(pre[0]).add(pre[1]);
        }
        int[] detectCycle = new int[numCourses];

        for(int i = 0; i < numCourses; i++){
            if(!dfs(adj, i, detectCycle, result)){
                return new int[]{};
            }
        }

        int[] output = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            output[i] = result.get(i);
        }


        return output;
    }

    public boolean dfs(Map<Integer, List<Integer>> adj, int course, int[] detectCycle, List<Integer> result){
        if(detectCycle[course] == 1){
            return false;
        }
        if(detectCycle[course] == 2){
            return true;
        }

        detectCycle[course] = 1;

        for(int prerequisite : adj.get(course)){
            if(!dfs(adj, prerequisite, detectCycle, result)){
                return false;
            }
        }

        detectCycle[course] = 2;
        result.add(course);

        return true;
    }
}
